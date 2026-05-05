package com.github.msx80.tilefest;

import com.github.msx80.omicron.basicutils.gui.BaseWidget;
import com.github.msx80.omicron.basicutils.gui.PartialDrawable;



/*
 * A Widget that draws a TileMap. It is intended to go inside a Scroller so that PartialDrawable.draw is called.
 */
public class MapWidget extends BaseWidget implements PartialDrawable {

	protected Drawer dr;
	protected TileMap tm;
	
	public MapWidget(TileMap tm) {
		super(tm.tileSize * tm.width(), tm.tileSize * tm.height());
		this.tm = tm;
		dr = new Drawer(tm);
	}

	
	public void setMap(TileMap m) {
		this.tm = m;
		
		this.w = m.width()*m.tileSize;
		this.h = m.height()*m.tileSize;
		dr = new Drawer(tm);
		this.invalidate();
	}

	
	@Override
	public void draw() {
		dr.draw(0,  0,  0, 0, tm.width(), tm.height());
	}
	
	public void draw(int fromx, int fromy, int w, int h) 
	{
		int ts = tm.tileSize;
		int sx = fromx / ts;
		int sy = fromy / ts;
		int dx = fromx % ts;
		int dy = fromy % ts;
		
		int tw = w / ts+2;
		int th = h / ts+2;
		
		if(sx+tw > tm.width()) tw = tm.width()-sx;
		if(sy+th > tm.height()) th = tm.height()-sy;
		
		int destx = fromx-dx;
		int desty = fromy-dy;
		
		dr.draw(destx,desty, sx, sy,tw,th);
		
	}

}
