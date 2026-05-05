package com.github.msx80.tilefest;

import static com.github.msx80.tilefest.Stuff.curLayer;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import com.github.msx80.omicron.api.Game;
import com.github.msx80.omicron.api.Pointer;
import com.github.msx80.omicron.api.Sys;
import com.github.msx80.omicron.api.SysConfig;
import com.github.msx80.omicron.api.SysConfig.VirtualScreenMode;
import com.github.msx80.omicron.basicutils.Colors;
import com.github.msx80.omicron.basicutils.gui.BaseWidget;
import com.github.msx80.omicron.basicutils.gui.Label;
import com.github.msx80.omicron.basicutils.gui.Scroller;
import com.github.msx80.omicron.basicutils.gui.WidgetManager;
import com.github.msx80.omicron.basicutils.gui.drawers.LineScrollbarDrawer;
import com.github.msx80.omicron.basicutils.gui.drawers.Pattern;
import com.github.msx80.omicron.basicutils.palette.Tic80;
import com.github.msx80.omicron.basicutils.text.TextDrawer.Align;
import com.github.msx80.omicron.basicutils.text.TextDrawerVariable;
import com.github.msx80.omicron.basicutils.text.richtext.Richprint;
import com.github.msx80.omicron.basicutils.text.richtext.Richtext;
import com.github.msx80.omicron.fantasyconsole.cartridges.ClasspathCartridge;
import com.github.msx80.tilefest.tools.FillTool;
import com.github.msx80.tilefest.tools.RubberTool;
import com.github.msx80.tilefest.tools.StampTool;
import com.github.msx80.tilefest.tools.TileTool;

public class Tilefest implements Game {

	private static final int SCREEN_HEIGHT = 360;
	private static final int SCREEN_WIDTH = 640;
	public static final int TILESET_SURFACE = 9; //8;
	private static final int SIDE_X = 503;
	
	Pointer m;
	
	TileMap map;
	TileMapTileMap tileMap;
	CustMapWidget mapWidget;
	MapWidget tilesetWidget;
	WidgetManager wm;
	// private int currentTile=0;
	
	Scroller scrollerMap;
	Scroller scrollerTile;
	
	UndoManager<TileMap, byte[]> undo;
		
	Set<Coord> stroke = null;
	
	Richtext[] help = {
			Richtext.from("HELP:"),
			Richtext.from("X=rubber"),
			Richtext.from("A=pick tile from map"),
			Richtext.from("Z=choose tile"),
			Richtext.from("S=fill"),
			Richtext.from("MouseLeft=stroke tile"),
			Richtext.from("MouseRight=pan map"),
	};
	private int tilemx = 0;
	private int tilemy = 0;
	private BaseWidget welcome;
	private Tool tool = Tool.NONE;
	private Label openFileLabel;

	
	public void init() throws Exception {
		
		this.wm = new WidgetManager(SCREEN_WIDTH, SCREEN_HEIGHT);
		this.wm.enableKeyboardInput();
		this.wm.setScrollBtn(1);
		
		
		
		
		
		
		/*} catch (Exception e) {
			e.printStackTrace();
			map = new TileMap(24, "Mappa di prova", 100, 100);
			map.addLayer(TILESET_SURFACE, 35, 41, 0);
			map.addLayer(TILESET_SURFACE, 35, 41, -1);
		}*/
		
		// Stuff.sprites = new SpriteSheet(map.tileSize, map.tileSize, 64);
		
		openFileLabel = (Label) wm.add(new Label("Unnamed file", Colors.WHITE).position(SIDE_X, 2));
		welcome = wm.add(new WelcomeUI(Capturing.of(() -> {
			
			String file = (String) Sys.hardware("com.github.msx80.omicron.plugins.builtin.FileOpPlugin", "CHOOSEOPEN", "");
			System.out.println(file);
			if(file!=null)
			{
				Sys.mem("lastopen", file);
				loadMapFile(file);
				setupMainGui();
			}
		
		}),Capturing.of(() -> {
			
			String file = Sys.mem("lastopen");
			if(file!=null)
			{
				loadMapFile(file);
				setupMainGui();
			}
			
		}), 
				(w,h,t) -> {
					
					map = new TileMap(t, "Mappa di prova", w, h);
					String file = (String) Sys.hardware("com.github.msx80.omicron.plugins.builtin.FileOpPlugin", "CHOOSEOPEN", "Choose your tileset png");
					System.out.println(file);
					if(file!=null)
					{
						int surfNum = (int) Sys.hardware("com.github.msx80.omicron.plugins.builtin.SurfacePlugin", "LOAD", file );
						int[] size = (int[]) Sys.hardware("com.github.msx80.omicron.plugins.builtin.SurfacePlugin", "SIZE", surfNum);
						System.out.println(Arrays.toString(size));
						map.addLayer(file, surfNum, size[0] / map.tileSize, size[1] / map.tileSize);
						setupMainGui();
						wm.remove(welcome);
					}
				})).position(100, 100);
		
	}
	private void loadMapFile(String file) throws IOException {
		openFileLabel.setText(file);
		String ff = file.replace('\\', '/');
		String fileName = ff.substring(ff.lastIndexOf("/")+1);
		String path = ff.substring(0, ff.lastIndexOf("/"));
		System.out.println(fileName);
		System.out.println(path);

		
		try(DataInputStream os = new DataInputStream( (InputStream) Sys.hardware("com.github.msx80.omicron.plugins.builtin.FileOpPlugin", "FILEREAD", file)) )
		{
			map = TileMap.load(os, new FileByNameLoader(path) );
			
			/*map = new TileMap(24, "Mappa di prova", 100, 100);
			map.addLayer("finto.png", TILESET_SURFACE, 64, 64);
			map.addLayer("finto2.png", 3, 576/16, 208/16);
			*/
		}
	}
	
	private void tileSelected(int x, int y, int w, int h)
	{
		if(w==1 && h == 1)
		{
			int currentTile = x + y*map.layer(curLayer).tilesPerRow; 
			activateTool(new TileTool(map.layer(curLayer), currentTile));
		}
		else
		{
			int currentTile = x + y*map.layer(curLayer).tilesPerRow;
			activateTool(new StampTool(map.layer(curLayer), currentTile, w, h));
		}
	}
	
	private void activateTool(Tool newTool) {
		tool = newTool;
		
		if (Stuff.tileUi!=null)
			Stuff.tileUi.parent().remove(Stuff.tileUi);
		
		if(tool instanceof TileTool)
		{
			Stuff.tileUi = wm.add(new TileUI(map, (TileTool) tool), SIDE_X, 100);
		}
		else if(tool instanceof StampTool)
		{
			Stuff.tileUi = wm.add(new StampUI(map, (StampTool) tool), SIDE_X, 100);
		}
		else if(tool == Tool.NONE)
		{
			Stuff.tileUi = wm.add(new Label("Empty tool", Colors.WHITE), SIDE_X, 100);
		}
		else
		{
			Stuff.tileUi = wm.add(new Label("Altro: "+tool.name(), Colors.WHITE), SIDE_X, 100);
		}
		
	}
	private void setupMainGui() {
		this.mapWidget = new CustMapWidget(map);
		
		Stuff.onMapChange.add(mapWidget::setMap);
		Stuff.onMapChange.add(m -> activateTool(Tool.NONE));
		
		this.tileMap = new TileMapTileMap(map);
		this.tilesetWidget = new SelectableMapWidget(tileMap.tileMapTileMap[0], this::tileSelected);
		
		Stuff.onLayerSelect.add(n -> {
			System.out.println("Selected tileset "+n);
			activateTool(Tool.NONE);
			tilesetWidget.setMap(tileMap.tileMapTileMap[n]);
		});
		Stuff.onMapChange.add(n -> {
			tilesetWidget.setMap(tileMap.tileMapTileMap[Stuff.curLayer]);
		});
		
		scrollerMap = new Scroller(500, 360, mapWidget, new LineScrollbarDrawer( Colors.RED, Colors.BLUE),  new LineScrollbarDrawer(Colors.RED, Colors.BLUE));
		scrollerMap.setBg(new Pattern(8, Colors.from(20, 20, 20), Colors.from(40, 40, 40))); // new SolidColor(0, Colors.RED));
		scrollerTile = new Scroller(500, 360, tilesetWidget, new LineScrollbarDrawer( Colors.RED, Colors.BLUE),  new LineScrollbarDrawer( Colors.RED, Colors.BLUE));
		
		wm.add(scrollerMap, 0, 0);
		

		wm.add(new TButton("Save", b -> {saveMap();}), SIDE_X, 200);
		wm.add(new TButton("Test", b -> {
			System.out.println( Arrays.toString( (int[]) Sys.hardware("com.github.msx80.omicron.plugins.builtin.SurfacePlugin", "SIZE", TILESET_SURFACE) ));
		}), SIDE_X, 220);

		
		LayersUI lay = wm.add(new LayersUI( map), SIDE_X, 12);
		
		
		
		activateTool(Tool.NONE);
		
		
		undo = new UndoManager<>(10, TileMap::save, e -> TileMap.load(e, new SheetAsFoundLoader()));
		
		wm.add(new TButton("Undo", b -> {

			try {
				TileMap tu = undo.undo(this.map);
				if(tu!=null)
				{
					this.map = tu;
					lay.setMap(tu);
					mapWidget.setMap(tu);
					
				}
			} catch (Exception e) {
				throw new RuntimeException(e); 
				
			}
		
		}), SIDE_X, 240);
		
		wm.add(new TButton("Redo", b -> {

			try {
				TileMap tu = undo.redo(this.map);
				if(tu!=null)
				{
					this.map = tu;
					lay.setMap(tu);
					mapWidget.setMap(tu);
					
				}
			} catch (Exception e) {
				throw new RuntimeException(e); 
				
			}
		
		}), SIDE_X+40, 240);
		Stuff.doMapChange(map);
	}
	private void saveMap() 
	{
		String file = openFileLabel.getText();
		if(file == null || file.isEmpty() || file.equals("Unnamed file"))
		{
			file = (String) Sys.hardware("com.github.msx80.omicron.plugins.builtin.FileOpPlugin", "CHOOSESAVE", "Select map filename to save");
			Sys.mem("lastopen", file);
			openFileLabel.setText(file);
		}
		Path p = Paths.get(file);
		if (Files.exists(p) && Files.isDirectory(p)) {
			throw new RuntimeException("Path is a folder!");
		}
		Path folder = p.getParent();
		relativizePaths(folder);
		
		try(DataOutputStream os = new DataOutputStream( (OutputStream) Sys.hardware("com.github.msx80.omicron.plugins.builtin.FileOpPlugin", "FILEWRITE", file)) )
		{
			map.save(os);
		} 
		catch (Exception e) {
			throw new RuntimeException(e);
		} 
	}
	
	private void relativizePaths(Path folder) {
		for (Layer l : map.layers) {
			Path or = Paths.get(l.fileName);
			if(or.isAbsolute())
			{
				Path fn = or.getFileName();
				Path p = or.getParent();
				p  = folder.relativize(p);
				l.fileName = p.resolve(fn).toString();
			}
		}
		
	}
	public void render() {
		Sys.clear(Tic80.BLACK);
		Sys.color(Colors.WHITE);
		wm.drawChildren();
		
		
		if(map!=null)
		{
			String tile = "";
			if(wm.getOver() == mapWidget)
			{
				tile = " tile:"+map.layer(curLayer).data.getTile(tilemx, tilemy);
			}
			TextDrawerVariable.DEFAULT.print("Layer:"+curLayer+" - "+tilemx+"x"+tilemy+tile+" fps: "+Sys.fps()+" Tool: "+tool.name(), 10, 10);
			
			Richprint.print(help, SIDE_X, 300, 1, TextDrawerVariable.DEFAULT, Align.LEFT);
		}
		
	}
	@Override
	public boolean loop() throws Exception 
	{
		if(map!=null)
		{
			tilemx = ( Sys.pointers()[0].x() - mapWidget.getX()) / map.tileSize;
			tilemy = ( Sys.pointers()[0].y() - mapWidget.getY()) / map.tileSize;
			
			if(Sys.controllers()[0].btn(1))
			{
				activateTool(new RubberTool(map.layer(curLayer)));
			}
			if(Sys.controllers()[0].btn(2))
			{
				int currentTile = map.layer(curLayer).data.getTile(tilemx, tilemy);
				if(currentTile == -1)
					activateTool(new RubberTool(map.layer(curLayer)));
				else
					activateTool(new TileTool(map.layer(curLayer), currentTile));
			}
			if(Sys.controllers()[0].btn(3))
			{
				if(tool instanceof TileTool)
				{
					activateTool(new FillTool(map.layer(curLayer), ((TileTool)tool).currentTile));
				} 
				else if(tool instanceof RubberTool)
				{
					activateTool(new FillTool(map.layer(curLayer), -1));
				} 
			}
			
			
			if(Sys.controllers()[0].btn(0))
			{
				// z is down
				if (wm.children().contains(scrollerMap)) {
					wm.remove(scrollerMap);
					wm.add(scrollerTile, 0, 0);
				}
		
			}
			else
			{
				if (wm.children().contains(scrollerTile)) {
					wm.remove(scrollerTile);
					wm.add(scrollerMap, 0, 0);
				}
				if(wm.getOver() == mapWidget)
				{
					if(curLayer >= 0)
					{
						if (Sys.pointers()[0].btn(0)) {
							
							if(stroke == null)
							{
								System.out.println("Stroke started");
								undo.record(map);
								stroke = new HashSet<>();
								tool.beginStroke(tilemx, tilemy);
							}
							// map.layer(curLayer).data.setTile(tilemx, tilemy, currentTile);
							tool.continueStroke(tilemx, tilemy);
							stroke.add(Coord.of(tilemx, tilemy));
						}
					}
					
				}
				
				if(!Sys.pointers()[0].btn(0))
				{
					if(stroke != null)
					{
						System.out.println("Stroke finished: "+stroke);
				
						
						tool.endStroke(tilemx, tilemy);
						stroke = null;
					}
				}
			}
			
		}
		
		wm.update();
		if (wm.getOver() instanceof Updateable)
		{
			((Updateable)wm.getOver()).update();
		}
		
		render();
		return false;
	}
	@Override
	public SysConfig sysConfig() {
		
		return new SysConfig(SCREEN_WIDTH, SCREEN_HEIGHT, VirtualScreenMode.FILL_SIDE, "tilefest", "tilefest");
	}
	
	public static void main(String[] args) {
		com.github.msx80.omicron.DesktopLauncher.launch(new ClasspathCartridge("Tilefest", "com.github.msx80.tilefest", "Tilefest"), false, args);

	}
	
}
