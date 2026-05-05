package com.github.msx80.tilefest;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

import com.github.msx80.omicron.api.Sys;
import com.github.msx80.omicron.basicutils.Colors;
import com.github.msx80.omicron.basicutils.gui.Button;
import com.github.msx80.omicron.basicutils.gui.CheckButton;
import com.github.msx80.omicron.basicutils.gui.Container;
import com.github.msx80.omicron.basicutils.gui.Label;
import com.github.msx80.omicron.basicutils.gui.drawers.Background;
import com.github.msx80.omicron.basicutils.gui.drawers.OutlineRectangle;
import com.github.msx80.omicron.basicutils.gui.drawers.SolidColor;

public class LayersUI extends Container {

	private CheckButton[] visible;
	private Button[] activate, importz;
	private Button[] chooseSheet;
	
	Background selectedBg = new SolidColor(0, Colors.from(100, 100, 100));
	
	
	public LayersUI(TileMap tm) {
		setBg( new OutlineRectangle(Colors.from(20, 20, 20), Colors.from(50, 50, 50)) );
		
		setMap(tm);
		Stuff.onMapChange.add(this::setMap);
		
	}


	public void setMap(TileMap tm) {
		
		this.removeAll();
		
		this.add(new Label("Layers", Colors.WHITE), 2, 2);
		
		
		
		visible = new CheckButton[tm.layerCount()];
		activate = new TButton[tm.layerCount()];
		chooseSheet = new TButton[tm.layerCount()];
		importz = new TButton[tm.layerCount()];
		
		int yy = 20;
		
		for (int i = 0; i < visible.length; i++) {
			int n = i;
			
			Container c = new Container();
			c.setBg(Background.NONE);
			
			c.add(new Label(""+i, Colors.from(200,200,200)), 1, 2);
			
			visible[i] = c.add(new CheckButton( "Visible", e -> 
			{
				tm.layer(n).visible = ((CheckButton)e).isChecked();
			}, Background.NONE).setChecked(true), 8, 2);
			
			activate[i] = c.add(new TButton( "Activate",  e->{
				if(Stuff.curLayer >= 0) ((Container)activate[Stuff.curLayer].parent()).setBg(Background.NONE);
				Stuff.curLayer = n;
				((Container)activate[Stuff.curLayer].parent()).setBg(selectedBg);
				Stuff.doLayerSelect(n);
			} ), 50, 0);

			chooseSheet[i] = c.add(new TButton( "Tiles",  e->{
				
				
				String file = (String) Sys.hardware("com.github.msx80.omicron.plugins.builtin.FileOpPlugin", "CHOOSEOPEN", "");
				System.out.println(file);
				
				if(file!=null)
				{
					String ff = file.replace('\\', '/');
					String fileName = ff.substring(ff.lastIndexOf("/")+1);
					int surfNum = (int) Sys.hardware("com.github.msx80.omicron.plugins.builtin.SurfacePlugin", "LOAD", file );
					int[] size = (int[]) Sys.hardware("com.github.msx80.omicron.plugins.builtin.SurfacePlugin", "SIZE", surfNum);
					System.out.println(Arrays.toString(size));
					Layer l = tm.layer(n);
					l.fix(size[0] / tm.tileSize, size[1] / tm.tileSize, surfNum, fileName);
					/*l.sheetNum = surfNum;
					l.fileName = fileName;
					l.tilesPerRow = size[1] / tm.tileSize;
					l.tilesPerColumn = size[0] / tm.tileSize;*/
					
					Stuff.doMapChange(tm);
				}
				
			} ), 90, 0);

			importz[i] = c.add(new TButton( "Imp",  e->{
				
				
				String file = (String) Sys.hardware("com.github.msx80.omicron.plugins.builtin.FileOpPlugin", "CHOOSEOPEN", "");
				System.out.println(file);
				
				if(file!=null)
				{
					InputStream is = (InputStream) Sys.hardware("com.github.msx80.omicron.plugins.builtin.FileOpPlugin", "FILEREAD", file);
										
					Layer l = tm.layer(n);
					int[] data = l.data.getData();
					for (int j = 0; j < data.length; j++) {
						try {
							data[j] = is.read();
						} catch (IOException e1) {
							throw new RuntimeException(e1);
						}
					}
					/*l.sheetNum = surfNum;
					l.fileName = fileName;
					l.tilesPerRow = size[1] / tm.tileSize;
					l.tilesPerColumn = size[0] / tm.tileSize;*/
					
					Stuff.doMapChange(tm);
				}
				
			} ), 116, 0);
			
			this.add(c, 2, yy);
			yy+=12;
			
			if(i == Stuff.curLayer)
			{
				c.setBg(selectedBg);
			}
		}
		
		this.add(new TButton("Add Layer", e->{
			
			String file = (String) Sys.hardware("com.github.msx80.omicron.plugins.builtin.FileOpPlugin", "CHOOSEOPEN", "");
			System.out.println(file);
			if(file!=null)
			{
				String ff = file.replace('\\', '/');
				String fileName = ff.substring(ff.lastIndexOf("/")+1);
				System.out.println(fileName);

				int surfNum = (int) Sys.hardware("com.github.msx80.omicron.plugins.builtin.SurfacePlugin", "LOAD", file );
				int[] size = (int[]) Sys.hardware("com.github.msx80.omicron.plugins.builtin.SurfacePlugin", "SIZE", surfNum);
				System.out.println(Arrays.toString(size));
				
				Layer l = tm.addLayer(ff, surfNum, size[0] / tm.tileSize, size[1] / tm.tileSize);
				l.fill(-1);
				
				Stuff.doMapChange(tm);
			}
			
			
		})).position(40, 0);
	}




}
