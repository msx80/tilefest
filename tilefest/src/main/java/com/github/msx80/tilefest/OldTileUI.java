package com.github.msx80.tilefest;

import static com.github.msx80.tilefest.Stuff.curLayer;

import com.github.msx80.omicron.basicutils.Colors;
import com.github.msx80.omicron.basicutils.gui.CheckButton;
import com.github.msx80.omicron.basicutils.gui.Container;
import com.github.msx80.omicron.basicutils.gui.ImageWidget;
import com.github.msx80.omicron.basicutils.gui.Label;
import com.github.msx80.omicron.basicutils.gui.drawers.Background;
import com.github.msx80.omicron.basicutils.gui.drawers.DrawBackground;
import com.github.msx80.omicron.basicutils.gui.drawers.OutlineRectangle;
import com.github.msx80.omicron.basicutils.gui.drawers.SolidColor;

public class OldTileUI extends Container {

	private Label label;
	private ImageWidget image;
	private CheckButton[] bits = new CheckButton[8];
	
	private static final String[] NAMES = {"walkable", "wall", "visible", "water", "breakable", "block", "door", "special"};
	
	private int currentTile;
	private TileMap tm;
	
	public OldTileUI(int tileSize, TileMap tm) {
		this.tm = tm;
		
		setBg( new OutlineRectangle(Colors.from(20, 20, 20), Colors.from(50, 50, 50)) );
		
		this.add(new Label("Tile Info", Colors.WHITE), 2, 2);
		
		label = this.add(new Label("Id: "+0, Colors.WHITE), 2, 10);
		image = this.add(new ImageWidget(new SolidColor(0, Colors.from(255, 30, 255)), tileSize, tileSize), 50, 2);
		
		int yy = 20;
		
		for (int i = 0; i < bits.length; i++) {
			int n = i;
			bits[i] = this.add(new CheckButton(NAMES[i], e -> {
				setBit(n, ((CheckButton)e).isChecked() );
			}, Background.NONE), 2, yy+=8);
		}
		setMap(tm);
		
		select(-1, -1);
		Stuff.onMapChange.add(this::setMap);
		Stuff.onLayerSelect.add(this::setLayer);
	}

	private void setLayer(Integer newLayerSelected)
	{
		if(currentTile>=tm.layer(curLayer).tileCount())
		{
			currentTile = 0;
		}
		select(currentTile, curLayer);
	}
	private void setMap(TileMap tm)
	{
		this.tm = tm;
		if(currentTile>=tm.layer(curLayer).tileCount())
		{
			currentTile = 0;
		}
		select(currentTile, curLayer);
	}

	private void setBit(int i, boolean checked) {
		if(currentTile == -1) return;
		Layer ll = tm.layer(curLayer);
		ll.setBit(currentTile, i, checked);

		System.out.println( Integer.toBinaryString(ll.bits[currentTile]));
		
	}


	public void select(int currentTile, int layer) {
		
		
		if(currentTile == -1)
		{
			label.setText("Rubber");
			image.setImg(new SolidColor(0, Colors.from(255, 30, 255)));
			for (int i = 0; i < bits.length; i++) {
				
				bits[i].setChecked( false );
			}
		}
		else
		{
			Layer l = tm.layers.get(layer);
			int maxTile = l.tilesPerColumn * l.tilesPerRow;
			if(currentTile >= maxTile) {
				System.out.println("Tile num too big!!");
				return;
			}
			this.currentTile = currentTile;
			
			label.setText("Id: "+currentTile);
			Background b = new DrawBackground(l.sheetNum, (currentTile % l.tilesPerRow) * tm.tileSize, (currentTile / l.tilesPerRow) * tm.tileSize); 
			
					// /new SpriteBackground(Stuff.sprites, currentTile, tm.layers.get(layer).sheetNum)
			image.setImg(b);
			
			for (int i = 0; i < bits.length; i++) {
				bits[i].setChecked( tm.layer(layer).bit(currentTile, i) );
			}
		}
		
	}

}
