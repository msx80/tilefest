package com.github.msx80.tilefest;

import com.github.msx80.omicron.api.Sys;
import com.github.msx80.omicron.basicutils.Colors;
import com.github.msx80.omicron.basicutils.gui.drawers.Background;

public class TButtonBackground implements Background {

	public TButtonBackground() {
		super();
	}

	@Override
	public void draw(int x, int y, int w, int h) {
		Sys.fill(0, x+1, y+1, w-1, h-1, Colors.DIMGRAY_OR_DIMGREY);
		Sys.fill(0, x, y, w-1, h-1, Colors.SADDLEBROWN);

	}

	@Override
	public int getMargin() {
		return 2;
	}

}
