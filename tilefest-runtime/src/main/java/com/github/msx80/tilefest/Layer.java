package com.github.msx80.tilefest;

import com.github.msx80.omicron.basicutils.MapDrawer.MapDataArray;

public class Layer 
{
	public int tilesPerRow;
	public int tilesPerColumn;
	public int sheetNum;
	public MapDataArray data;
	public int[] bits;
	public String fileName;
	public boolean visible;
	
	public Layer(int tilesPerRow, int tilesPerColumn, int sheetNum, MapDataArray data, String fileName) {
		super();
		this.data = data;
		this.visible = true;
		fix(tilesPerRow, tilesPerColumn, sheetNum,  fileName);
	}

	public void fill(int tileId)
	{
		int[] d = this.data.getData();
		for (int j = 0; j < d.length; j++) {
			d[j] = tileId;
		}
	}

	public void fix(int tilesPerRow, int tilesPerColumn, int sheetNum, String fileName) {
		this.fileName = fileName;
		this.tilesPerRow = tilesPerRow;
		this.tilesPerColumn = tilesPerColumn;
		this.sheetNum = sheetNum;
		
		int[] oldbits = this.bits;
		
		this.bits = new int[tilesPerColumn * tilesPerRow];
		
		// copy bits from old to new. Technically we should handle width etc but this is enougth for same width png updates.
		if(oldbits != null) {
			for (int i = 0; i < Math.min(oldbits.length, bits.length); i++) {
				bits[i] = oldbits[i];
			}
		}
		
		// if any tile was too high index, crop it.
				int max = this.tileCount();
				int[] d = this.data.getData();
				for (int j = 0; j < d.length; j++) {
					if(d[j]>=max) {
						d[j] = max-1;
					}
				}
	}
	
	
	public boolean bit(int tileNum, int bit)
	{
		boolean val = (bits[tileNum] & (1<<bit)) != 0;
		return val;
	}	
	public void setBit(int tileNum, int bit, boolean value)
	{
		if(value)
		{
			bits[tileNum] |= (1<<bit);
		}
		else
		{
			bits[tileNum] &= ~(1<<bit);
		}
	}


	public int tileCount() {
		
		return tilesPerColumn * tilesPerRow;
	}


	@Override
	public String toString() {
		return "Layer [tilesPerRow=" + tilesPerRow + ", tilesPerColumn=" + tilesPerColumn + ", sheetNum=" + sheetNum
				+ "]";
	}
	
	
	
}
