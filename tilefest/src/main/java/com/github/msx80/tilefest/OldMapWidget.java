package com.github.msx80.tilefest;



import com.github.msx80.omicron.basicutils.MapDrawer;
import com.github.msx80.omicron.basicutils.gui.Clickable;
import com.github.msx80.omicron.basicutils.gui.ParentWidget;
import com.github.msx80.omicron.basicutils.gui.PartialDrawable;
import com.github.msx80.omicron.basicutils.gui.Scroller;
import com.github.msx80.omicron.basicutils.gui.Widget;

@Deprecated
public class OldMapWidget implements Widget, Clickable, PartialDrawable {

	MapDrawer[] md;
	
	private int x,y,w,h;

	private ParentWidget parent;
	
	private int selx = -1;
	private int sely = -1;

	private TileMap m;

	public OldMapWidget(int x, int y, TileMap m) {
		this.x = x;
		this.y = y;
		if (m!=null) setMap(m);

	}

	public void setMap(TileMap m) {
		this.m = m;
		
		this.w = m.width()*m.tileSize;
		this.h = m.height()*m.tileSize;
		md = new MapDrawer[m.layerCount()];
		for (int i = 0; i < m.layerCount(); i++) {
			md[i] = new MapDrawer( m.tileSize, m.tileSize, m.layer(i).tilesPerRow, m.layer(i).data);
			
		}
	}

	@Override
	public void draw() {
		throw new UnsupportedOperationException("shouldn't be called");
	}

	@Override
	public ParentWidget parent() {
		
		return parent;
	}

	@Override
	public OldMapWidget parent(ParentWidget parent) {
		this.parent = parent;
		return this;

	}

	@Override
	public int getX() {
		
		return x;
	}

	@Override
	public int getY() {
		
		return y;
	}

	@Override
	public int getW() {
		
		return w;
	}

	@Override
	public int getH() {
		return h;
	}

	@Override
	public Widget size(int w, int h) {
		
		return this;
	}

	@Override
	public OldMapWidget position(int x, int y) {
		this.x = x;
		this.y = y;
		invalidate();
		return this;

	}

	@Override
	public void click(int px, int py) 
	{
		System.out.println("Clicked "+px+" "+py);
		
		selx = px / m.tileSize;
		sely = py / m.tileSize;
	}

	@Override
	public void draw(int fromx, int fromy, int w, int h) 
	{
		if(m.layerCount()==0) return;
		int sx = fromx/m.tileSize;
		int sy = fromy/m.tileSize;
		int dx = fromx%m.tileSize;
		int dy = fromy%m.tileSize;
		
		int tw = w /m.tileSize+2;
		int th = h /m.tileSize+2;
		
		if(sx+tw > md[0].getMap().getWidth()) tw = md[0].getMap().getWidth()-sx;
		if(sy+th > md[0].getMap().getHeight()) th = md[0].getMap().getHeight()-sy;
		
		int destx = fromx-dx;
		int desty = fromy-dy;
		
		for (int i = 0; i < md.length; i++) {
			Layer l = m.layer(i);
			if(l.visible)
			{
				md[i].draw(l.sheetNum, destx,desty, sx, sy,tw,th);
			}
		}
	}

	
	public void showCoords() {
		((Scroller)this.parent).ensureVisible(null, selx*m.tileSize, sely*m.tileSize, m.tileSize, m.tileSize);
		
	}


}
