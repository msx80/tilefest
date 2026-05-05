package com.github.msx80.tilefest;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import com.github.msx80.omicron.basicutils.gui.Widget;


public class Stuff {

	// public static SpriteSheet sprites;
	public static Widget tileUi;
	public static int curLayer = 0;
	
	public static List<Consumer<TileMap>> onMapChange = new ArrayList<>();
	public static List<Consumer<Integer>> onLayerSelect = new ArrayList<>();
	
	public static void doMapChange(TileMap map)
	{
		extracted(map, onMapChange);
	}
	
	public static void doLayerSelect(Integer layer)
	{
		extracted(layer, onLayerSelect);
	}

	private static <T> void extracted(T map, List<Consumer<T>> onMapChange2) {
		for (Consumer<T> runnable : onMapChange2) {
			runnable.accept(map);
		}
	}
}
