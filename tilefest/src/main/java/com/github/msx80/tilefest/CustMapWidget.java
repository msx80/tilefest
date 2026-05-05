package com.github.msx80.tilefest;

import com.github.msx80.omicron.api.Pointer;
import com.github.msx80.omicron.api.Sys;
import com.github.msx80.omicron.basicutils.Colors;
import com.github.msx80.omicron.basicutils.ShapeDrawer;

public class CustMapWidget extends MapWidget {

	public CustMapWidget(TileMap tm) {
		super(tm);
	}

	@Override
	public void draw(int fromx, int fromy, int w, int h) {
		super.draw(fromx, fromy, w, h);
		Pointer m = Sys.pointers()[0];
		
		int xx = (m.x()-this.getAbsoluteX()) / this.tm.tileSize;
		int yy = (m.y()-this.getAbsoluteY()) / this.tm.tileSize;
		
		ShapeDrawer.outline(xx*tm.tileSize, yy*tm.tileSize, tm.tileSize, tm.tileSize, 0, Colors.WHITE);
	}

	
}
