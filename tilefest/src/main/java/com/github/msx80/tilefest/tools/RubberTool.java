package com.github.msx80.tilefest.tools;

import com.github.msx80.tilefest.Layer;
import com.github.msx80.tilefest.Tool;

public class RubberTool implements Tool {
	
	Layer l;
		
	public RubberTool(Layer l) {
		super();
		this.l = l;
	}

	@Override
	public String name() {
		return "Rubber";
	}

	@Override
	public void beginStroke(int x, int y) {
		
	}

	@Override
	public void continueStroke(int x, int y) {
		l.data.setTile(x, y, -1);
	}

	@Override
	public void endStroke(int x, int y) {
	}

}
