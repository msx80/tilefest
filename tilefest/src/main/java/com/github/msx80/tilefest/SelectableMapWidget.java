package com.github.msx80.tilefest;

import com.github.msx80.omicron.api.Pointer;
import com.github.msx80.omicron.api.Sys;
import com.github.msx80.omicron.basicutils.Colors;
import com.github.msx80.omicron.basicutils.ShapeDrawer;

public class SelectableMapWidget extends MapWidget implements Updateable {

	int tx = 0;
	int ty = 0;
	boolean dragging = false;
	private int startX;
	private int startY;
	private AreaSelected onSelect;
	
	static interface AreaSelected
	{
		void selected(int x, int y, int w, int h);
	}

	
	public SelectableMapWidget(TileMap tm, AreaSelected onSelect) {
		super(tm);
		this.onSelect = onSelect;
	}

	@Override
	public void draw(int fromx, int fromy, int w, int h) {
		super.draw(fromx, fromy, w, h);
		
		ShapeDrawer.outline(tx*tm.tileSize, ty*tm.tileSize, tm.tileSize, tm.tileSize, 0, Colors.WHITE);
		if (dragging) {
			ShapeDrawer.outline(startX*tm.tileSize, startY*tm.tileSize,
					(tx-startX+1)*tm.tileSize, (ty-startY+1)*tm.tileSize, 0, Colors.RED);
		}
	}

	public void update() 
	{
		Pointer m = Sys.pointers()[0];
		
		tx = (m.x()-this.getAbsoluteX()) / this.tm.tileSize;
		ty = (m.y()-this.getAbsoluteY()) / this.tm.tileSize;
		
		if(m.btn(0))
		{
			if(dragging)
			{
				
			}
			else
			{
				dragging = true;
				startX = tx;
				startY = ty;
			}
		}
		else
		{
			if(dragging)
			{
				dragging  = false;
				System.out.println("Area = "+startX+","+startY+" - "+tx+","+ty);
				onSelect.selected(startX, startY, (tx-startX+1), (ty-startY+1));
			}
		}
	}

	
}
