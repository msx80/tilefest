package com.github.msx80.tilefest;

public class TileMapTileMap {

	public TileMap[] tileMapTileMap;
	
	public TileMapTileMap(TileMap original) {
		this.calculateTileMap(original);
		Stuff.onMapChange.add(this::calculateTileMap);
	}
	
	private void calculateTileMap(TileMap original) {
		
		// this one has one tilemap for each layer of the main map
		// it would have been nice to have a single tilemap tilemap with the same number of layers as the original
		// but it's possible that those layers have different tilemap sizes.
		
		System.out.println("Recalculating tilemap with "+original.layerCount()+" layers");
		
		tileMapTileMap = new TileMap[original.layerCount()];
		for (int k = 0; k < original.layerCount(); k++) {
			Layer l = original.layer(k);
			System.out.println("Layer "+k+": "+l);
			
			TileMap tiles = new TileMap(original.tileSize, "Tileset"+k, l.tilesPerRow, l.tilesPerColumn);
				
			tiles.addLayer("tilemap"+k+".png", l.sheetNum, l.tilesPerRow, l.tilesPerColumn);
			
			int[] md = tiles.layer(0).data.getData();
			
			for (int i = 0; i < md.length; i++) {
				md[i] = i;
			}
			tileMapTileMap[k] = tiles;
		}
	}
}
