package com.github.msx80.tilefest;

import com.github.msx80.omicron.basicutils.Colors;
import com.github.msx80.omicron.basicutils.gui.CheckButton;
import com.github.msx80.omicron.basicutils.gui.Container;
import com.github.msx80.omicron.basicutils.gui.ImageWidget;
import com.github.msx80.omicron.basicutils.gui.Label;
import com.github.msx80.omicron.basicutils.gui.drawers.Background;
import com.github.msx80.omicron.basicutils.gui.drawers.DrawBackground;
import com.github.msx80.omicron.basicutils.gui.drawers.OutlineRectangle;
import com.github.msx80.tilefest.tools.TileTool;

public class TileUI extends Container {
	
	private static final String[] NAMES = {"walkable", "wall", "visible", "water", "breakable", "block", "door", "special"};
	
	public TileUI(TileMap tm, TileTool tool) {
		
		setBg( new OutlineRectangle(Colors.from(20, 20, 20), Colors.from(50, 50, 50)) );
		
		this.add(new Label("Tile Info", Colors.WHITE), 2, 2);
		
		this.add(new Label("Id: "+tool.currentTile, Colors.WHITE), 2, 10);
		Background b = new DrawBackground(tool.l.sheetNum, (tool.currentTile % tool.l.tilesPerRow) * tm.tileSize, (tool.currentTile / tool.l.tilesPerRow) * tm.tileSize); 
		this.add(new ImageWidget(b, tm.tileSize, tm.tileSize), 50, 2);
		
		int yy = 20;
		CheckButton[] bits = new CheckButton[8];
		for (int i = 0; i < bits.length; i++) {
			int n = i;
			bits[i] = this.add(new CheckButton(NAMES[i], e -> {
				
				boolean checked = ((CheckButton)e).isChecked() ;
				
				tool.l.setBit(tool.currentTile, n, checked);

				System.out.println( Integer.toBinaryString(tool.l.bits[tool.currentTile]));
				
				
			}, Background.NONE), 2, yy+=8).setChecked( tool.l.bit(tool.currentTile, i) );
		}
		
	}



}
