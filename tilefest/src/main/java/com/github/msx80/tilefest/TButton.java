package com.github.msx80.tilefest;

import com.github.msx80.omicron.basicutils.gui.Button;
import com.github.msx80.omicron.basicutils.gui.Event;
import com.github.msx80.omicron.basicutils.text.TextDrawerVariable;

public class TButton extends Button {

	public TButton(String text, Event onClick) {
		super(text, TextDrawerVariable.DEFAULT, onClick, new TButtonBackground());
		
	}

}
