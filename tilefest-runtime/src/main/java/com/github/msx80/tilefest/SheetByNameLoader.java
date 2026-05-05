package com.github.msx80.tilefest;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Load sheets from omicron using the number found in the filename.
 * So if filename is sheet5.png, will use sheet 5. Name must be in the "sheetN.png" form.
 * This is what you usually want to use inside an omicron game using tilefest.
 */
public class SheetByNameLoader implements SheetLoader {

	@Override
	public int loadSheet(Layer l) {
		Path p = Paths.get(l.fileName);
		String fileName = p.getFileName().toString();
		if(fileName.startsWith("sheet") && fileName.endsWith(".png"))
		{
			String num = fileName.substring(5, fileName.length()-4);
			System.out.println(num);
			return Integer.parseInt(num);
		}
		
		throw new RuntimeException("Name doesn't match a sheet name: "+l.fileName);
	}

}
