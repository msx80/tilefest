package com.github.msx80.tilefest;

import com.github.msx80.omicron.api.Sys;

public class FileByNameLoader implements SheetLoader {

	private String folder;
		
	public FileByNameLoader(String folder) {
		super();
		this.folder = folder;
	}

	@Override
	public int loadSheet(Layer l) {
		String file = folder+"/"+l.fileName;
		int surfNum = (int) Sys.hardware("com.github.msx80.omicron.plugins.builtin.SurfacePlugin", "LOAD", file );
		return surfNum;
	}

}
