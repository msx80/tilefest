package com.github.msx80.tilefest.tools;

import com.github.msx80.tilefest.Layer;
import com.github.msx80.tilefest.Tool;

public class StampTool implements Tool {
	
	public Layer l;
	public int currentTile;
	public int w;
	public int h;
	private int startx;
	private int starty;
	
	public StampTool(Layer l, int currentTile, int w, int h) {
		super();
		this.l = l;
		this.currentTile = currentTile;
		this.w = w;
		this.h = h;
	}

	@Override
	public String name() {
		return "Stamp";
	}

	@Override
	public void beginStroke(int x, int y) {
		this.startx = x;
		this.starty = y;
	}

	@Override
	public void continueStroke(int tx, int ty) {
		
		//boolean ok = ((tx-startx)%w == 0 ) && ((ty-starty)%h == 0 );
		//if (ok)
		{
			int tile;
			for (int y = 0; y < h; y++) {	
				tile = currentTile + y * l.tilesPerRow;
				for (int x = 0; x < w; x++) {
					l.data.setTile(tx+x, ty+y, tile);
					tile++;
				}
				
			}
		}

	}

	@Override
	public void endStroke(int x, int y) {
	}

}
