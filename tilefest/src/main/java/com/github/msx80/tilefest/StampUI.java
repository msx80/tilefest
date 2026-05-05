package com.github.msx80.tilefest;

import com.github.msx80.omicron.basicutils.Colors;
import com.github.msx80.omicron.basicutils.gui.Container;
import com.github.msx80.omicron.basicutils.gui.ImageWidget;
import com.github.msx80.omicron.basicutils.gui.Label;
import com.github.msx80.omicron.basicutils.gui.drawers.Background;
import com.github.msx80.omicron.basicutils.gui.drawers.DrawBackground;
import com.github.msx80.omicron.basicutils.gui.drawers.OutlineRectangle;
import com.github.msx80.tilefest.tools.StampTool;

public class StampUI extends Container {
	
	
	public StampUI(TileMap tm, StampTool tool) {
		
		setBg( new OutlineRectangle(Colors.from(20, 20, 20), Colors.from(50, 50, 50)) );
		
		this.add(new Label("Stamp tool", Colors.WHITE), 2, 2);
		
		
		Background b = new DrawBackground(tool.l.sheetNum, (tool.currentTile % tool.l.tilesPerRow) * tm.tileSize, (tool.currentTile / tool.l.tilesPerRow) * tm.tileSize); 
		this.add(new ImageWidget(b, tm.tileSize * tool.w, tm.tileSize*tool.h), 2, 10);
				
	}



}
