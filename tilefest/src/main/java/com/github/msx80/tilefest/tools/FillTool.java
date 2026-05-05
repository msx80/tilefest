package com.github.msx80.tilefest.tools;

import java.util.Deque;
import java.util.LinkedList;

import com.github.msx80.tilefest.Layer;
import com.github.msx80.tilefest.Tool;

public class FillTool implements Tool {
	
	public Layer l;
	public int currentTile;
	public int oldTile;
	
	public FillTool(Layer l, int currentTile) {
		super();
		this.l = l;
		this.currentTile = currentTile;
	}

	@Override
	public String name() {
		return "Fill";
	}

	@Override
	public void beginStroke(int x, int y) {
		oldTile = l.data.getTile(x, y);
	}

	@Override
	public void continueStroke(int x, int y) {
		
		fill(x, y);
		
		

	}

	private void fill(int x, int y) {
		Deque<int[]> coords = new LinkedList<>();
		
		coords.push(new int[]{x, y});
		
		while(!coords.isEmpty())
		{
			int[] c = coords.pop();
			x = c[0];
			y = c[1];
			
			l.data.setTile(x, y, currentTile);
			int t;
			
			if(x<l.data.getWidth()-1)
			{
				t = l.data.getTile(x+1, y);
				if (t==oldTile) coords.push(new int[]{x+1, y});
			}
			
			if(x>0)
			{
				t = l.data.getTile(x-1, y);
				if (t==oldTile) coords.push(new int[]{x-1, y});
			}
			
			if(y<l.data.getHeight()-1)
			{
				t = l.data.getTile(x, y+1);
				if (t==oldTile) coords.push(new int[]{x, y+1});
			}
	
			if(y>0)
			{
				t = l.data.getTile(x, y-1);
				if (t==oldTile) coords.push(new int[]{x, y-1});
			}
		}
		
		
	}

	@Override
	public void endStroke(int x, int y) {
	}

}
