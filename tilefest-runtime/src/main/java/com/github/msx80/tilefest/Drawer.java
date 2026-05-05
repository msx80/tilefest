package com.github.msx80.tilefest;

import com.github.msx80.omicron.basicutils.MapDrawer;
import com.github.msx80.omicron.basicutils.MapDrawer.MapData;

public class Drawer 
{
	MapDrawer drawer;
	private TileMap m;
	
	
	public Drawer(TileMap m)
	{
		this.drawer = new MapDrawer( m.tileSize, m.tileSize, 10, (MapData)null);
		this.m = m;
	}
	
	public void draw(int destx, int desty, int srctx, int srcty, int twidth, int theight)
	{
		for (int i = 0; i < m.layerCount(); i++) {
			Layer das = m.layer(i);
			if(das.visible)
			{
				drawer.setMap(das.data);
				drawer.setTilesPerRowOnSheet(das.tilesPerRow);
				drawer.draw(das.sheetNum, destx, desty, srctx, srcty, twidth, theight);
			}
		}
	}
}
