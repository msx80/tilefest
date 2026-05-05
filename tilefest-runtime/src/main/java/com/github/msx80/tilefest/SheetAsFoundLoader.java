package com.github.msx80.tilefest;

public class SheetAsFoundLoader implements SheetLoader {

	@Override
	public int loadSheet(Layer l) {
		return l.sheetNum;
	}

}
