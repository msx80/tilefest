package com.github.msx80.tilefest;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.github.msx80.omicron.basicutils.MapDrawer.MapDataArray;

public class TileMap 
{
	private static final byte[] MAGIC = "TILEMAP".getBytes(StandardCharsets.US_ASCII);
	private static final int VERSION = 2;
	public int tileSize;
	public String name;
	List<Layer> layers = new ArrayList<>();
	private int w;
	private int h;
	
	@SuppressWarnings("unused")
	private TileMap() {
		
	}
	
	public TileMap(int tileSize, String name, int w, int h) {
		super();
		this.tileSize = tileSize;
		this.name = name;
		this.w = w;
		this.h = h;
	}
	
	public Layer addLayer(String fileName, int sheetNum, int tilesPerRow, int tilesPerColumn)
	{
		MapDataArray m = new MapDataArray(w, h);
		Layer r = new Layer(tilesPerRow,tilesPerColumn, sheetNum, m, fileName);
		layers.add(r);
		return r;
	}	
	public Layer addLayer(String fileName, int sheetNum, int tilesPerRow, int tilesPerColumn, int fill)
	{
		Layer r = addLayer(fileName, sheetNum,tilesPerRow, tilesPerColumn);
		int[] arr = r.data.getData();
		for (int i = 0; i < arr.length; i++) {
			arr[i] = fill;
		}
		return r;
	}


	public byte[] save() throws Exception {
		try(ByteArrayOutputStream baos = new ByteArrayOutputStream())
		{
			try(DataOutputStream daos = new DataOutputStream(baos))
			{
				save(daos);
				daos.flush();
				return baos.toByteArray();
			}
		}
	}
	
	public void save(DataOutput os) throws Exception
	{
		os.write(MAGIC);
		os.writeInt(VERSION);
		os.writeUTF(name);
		os.writeInt(tileSize);
		os.writeInt(layers.size());
		
		os.writeInt(width());
		os.writeInt(height());
		
		for (Layer layer : layers) {
			os.writeInt(layer.sheetNum);
			os.writeInt(layer.tilesPerRow);
			os.writeInt(layer.tilesPerColumn);
			os.writeUTF(layer.fileName);
			
			os.writeBoolean(layer.visible);
			
			int[] d = layer.data.getData();
			for (int i = 0; i < d.length; i++) {
				os.writeInt(d[i]);
			}
			for (int i = 0; i < layer.bits.length; i++) {
				os.writeInt(layer.bits[i]);
			}
		}
	}

	public static TileMap load(DataInput is, SheetLoader loadMode)
	{
		try {
			byte[] magic = new byte[MAGIC.length];
			is.readFully(magic);
			if(!Arrays.equals(magic, MAGIC)) { throw new RuntimeException("Invalid format");}
			int version = is.readInt();
			if(version>VERSION) throw new RuntimeException("Unrecognized version "+version);
			String name = is.readUTF();
			int tileSize = is.readInt();
			int layerCount = is.readInt();
			
			int w = is.readInt();
			int h = is.readInt();
			TileMap tm = new TileMap(tileSize, name, w, h);
			
			for (int k = 0; k < layerCount; k++) {
				int sheetNum = is.readInt();
				int tilesPerRow = is.readInt();
				int tilesPerColumn = is.readInt();
				String fileName = is.readUTF();
				System.out.println("Loading layer spritesheet from: "+fileName);
				boolean visible = true;
				if(version>=2) visible = is.readBoolean();
				
				
				MapDataArray md = new MapDataArray(w, h);
				int[] d = md.getData();
				for (int i = 0; i < d.length; i++) {
					d[i] = is.readInt();
				}
				
				Layer l = new Layer(tilesPerRow, tilesPerColumn, sheetNum, md, fileName);
				for (int i = 0; i < l.bits.length; i++) {
					l.bits[i] = is.readInt();
				}
				l.visible = visible;

				l.sheetNum = loadMode.loadSheet(l);
				tm.layers.add(l);
			}
			return tm;
		}
		catch (RuntimeException e) {
			throw e;
		}
		catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
	
	public int height() {
		return h;
	}

	public int width() {
		return w;
	}
	
	public static TileMap load(byte[] is, SheetLoader loadMode)
	{
		try {
			try(DataInputStream d = new DataInputStream(new ByteArrayInputStream(is)))
			{
				return load(d, loadMode);
			}
		}
		catch (RuntimeException e) {
			throw e;
		}
		catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
	
	public int layerCount()
	{
		return layers.size();
	}
	
	public Layer layer(int n)
	{
		return layers.get(n);
	}
}
