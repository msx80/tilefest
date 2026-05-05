package com.github.msx80.tilefest.tools;

import com.github.msx80.tilefest.Layer;
import com.github.msx80.tilefest.Tool;

public class TileTool implements Tool {
	
	public Layer l;
	public int currentTile;
	
	
	
	public TileTool(Layer l, int currentTile) {
		super();
		this.l = l;
		this.currentTile = currentTile;
	}

	@Override
	public String name() {
		return "Tile";
	}

	@Override
	public void beginStroke(int x, int y) {
		
	}

	@Override
	public void continueStroke(int x, int y) {
		l.data.setTile(x, y, currentTile);

	}

	@Override
	public void endStroke(int x, int y) {
	}

}
