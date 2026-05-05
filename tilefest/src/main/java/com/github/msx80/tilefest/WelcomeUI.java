package com.github.msx80.tilefest;

import com.github.msx80.omicron.basicutils.Colors;
import com.github.msx80.omicron.basicutils.gui.Button;
import com.github.msx80.omicron.basicutils.gui.HorizontalAutobox;
import com.github.msx80.omicron.basicutils.gui.Label;
import com.github.msx80.omicron.basicutils.gui.VerticalAutobox;
import com.github.msx80.omicron.basicutils.gui.Widget;
import com.github.msx80.omicron.basicutils.gui.Wrap;
import com.github.msx80.omicron.basicutils.gui.drawers.OutlineRectangle;
import com.github.msx80.omicron.basicutils.text.TextDrawerFixed;

public class WelcomeUI extends Wrap {

	
	public WelcomeUI(Runnable loadMap, Runnable loadLast, TriConsumer<Integer, Integer, Integer> newMap) {
		super(getUI(loadMap, loadLast, newMap), new OutlineRectangle(Colors.BLACK, Colors.GREEN) {

			@Override
			public int getMargin() {
				
				return 5;
			}
			
		});
		
	}

	private static Widget getUI(Runnable loadMap, Runnable loadLast, TriConsumer<Integer, Integer, Integer> newMap) {

		EditorWidget mapSizeX = new EditorWidget(TextDrawerFixed.DEFAULT, 40, 6).setText("100");
		EditorWidget mapSizeY = new EditorWidget(TextDrawerFixed.DEFAULT, 40, 6).setText("100");
		EditorWidget tileSize = new EditorWidget(TextDrawerFixed.DEFAULT, 40, 6).setText("16");

		
		VerticalAutobox v = new VerticalAutobox(2);
		
		v.add(new Label("Welcome to TILEFEST", Colors.GREEN));
		v.add(new Label("What now?", Colors.WHITE));
		v.addSpacer(5);		
		v.add(new TButton("Load Map", e->{
			loadMap.run();
		}));
		v.addSpacer(5);
		v.add(new TButton("Load last one", e->{loadLast.run();}));
		v.addSpacer(5);
		v.add(new TButton("Create New Map", e->{
			
				newMap.accept(Integer.parseInt(mapSizeX.getText()), Integer.parseInt(mapSizeY.getText()), Integer.parseInt(tileSize.getText()));
			
		}));
		
		
		v.add(new Label("Map size:", Colors.WHITE));
		HorizontalAutobox hb = new HorizontalAutobox(2);
		
		
		hb.add(new Wrap(mapSizeX, new OutlineRectangle(Colors.BLACK, Colors.BLUE)) );
		hb.add(new Wrap(mapSizeY, new OutlineRectangle(Colors.BLACK, Colors.BLUE)) );
		
		v.add(hb);

		v.add(new Label("Tile size:", Colors.WHITE));
		
		
		v.add(new Wrap(tileSize, new OutlineRectangle(Colors.BLACK, Colors.BLUE)) );
		
		return v;
	}




}
