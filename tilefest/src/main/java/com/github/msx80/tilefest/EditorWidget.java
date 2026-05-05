package com.github.msx80.tilefest;

import java.util.EnumSet;

import com.badlogic.gdx.Input;
import com.github.msx80.Cursor;
import com.github.msx80.Editor;
import com.github.msx80.Modifiers;
import com.github.msx80.SpecialKeys;
import com.github.msx80.omicron.api.Sys;
import com.github.msx80.omicron.basicutils.Colors;
import com.github.msx80.omicron.basicutils.gui.BaseWidget;
import com.github.msx80.omicron.basicutils.gui.KeyboardListenerWidget;
import com.github.msx80.omicron.basicutils.gui.Texted;
import com.github.msx80.omicron.basicutils.text.TextDrawerFixed;


public class EditorWidget extends BaseWidget implements KeyboardListenerWidget, Texted {


	int charHeight;
	int charWidth;
	
	private Editor tb = new Editor();
	private TextDrawerFixed td;
	
	final EnumSet<Modifiers> mod = EnumSet.noneOf(Modifiers.class);
	private boolean focused;

	
	public EditorWidget(TextDrawerFixed font, int w, int h) {
		super(w, h);
		this.td = font;
		this.charHeight = font.height();
		this.charWidth = font.getStepping();
	}


	@Override
	public void draw() {

		
		// s.drawImage(img, 10,10,0,0,100,100);
		int y=0;
		// sys.color(Colors.GREEN);
		if(tb.isSelecting())
		{
			Cursor start = tb.getSelectionStart();
			Cursor end = tb.getSelectionEnd();
			
			// fill middle lines
			for (int i = start.line+1; i < end.line; i++) 
			{
				Sys.fill(0, 0, y+i*charHeight, tb.lines().get(i).length()*charWidth, charHeight, Colors.GREEN);
			}
			
			// beginning
			{
				int length;
				if(end.line == start.line)
				{
					length = end.pos-start.pos;
				}
				else
				{
					length = tb.lines().get(start.line).length() - start.pos;
				}
				Sys.fill(0, start.pos*charWidth, y+start.line*charHeight, length*charWidth, charHeight, Colors.GREEN);
			}
			
			// end
			if(end.line != start.line)
			{
				Sys.fill(0, 0, y+end.line*charHeight, end.pos*charWidth, charHeight, Colors.GREEN);
			}
			
		}
		
		for (int i = 0; i < tb.lines().size(); i++) 
		{
			StringBuilder line = tb.lines().get(i);
			td.print(line.toString(), 0, y);
			if(focused)
			{
				if(i == tb.cursor.line)
				{
					if( ((System.currentTimeMillis()>>9) % 2) == 0)
						Sys.fill(0, tb.cursor.pos*charWidth, y, 1, charHeight, Colors.GREEN);
				}
			}
			y+=charHeight;
		}
	}
	



	@Override
	public boolean keyDown(int keycode) {
		switch (keycode) {
		
		case Input.Keys.DOWN: 
			tb.processSpecialKey(SpecialKeys.DOWN, mod);
			break;
		case Input.Keys.UP: 
			tb.processSpecialKey(SpecialKeys.UP, mod);
			break;
		case Input.Keys.LEFT: 
			tb.processSpecialKey(SpecialKeys.LEFT, mod);
			break;
		case Input.Keys.RIGHT: 
			tb.processSpecialKey(SpecialKeys.RIGHT, mod);
			break;
		case Input.Keys.END: 
			tb.processSpecialKey(SpecialKeys.END, mod);
			break;
		case Input.Keys.HOME: 
			tb.processSpecialKey(SpecialKeys.HOME, mod);
			break;
		case Input.Keys.PAGE_UP: 
			tb.processSpecialKey(SpecialKeys.PGUP, mod);
			break;
		case Input.Keys.PAGE_DOWN: 
			tb.processSpecialKey(SpecialKeys.PGDOWN, mod);
			break;
		case Input.Keys.SHIFT_LEFT:
		case Input.Keys.SHIFT_RIGHT:
			mod.add(Modifiers.SHIFT);
			break;
		case Input.Keys.CONTROL_LEFT:
		case Input.Keys.CONTROL_RIGHT:
			mod.add(Modifiers.CTRL);
			break;
		default: return false;
		} 
			
		parent.ensureVisible(this, tb.cursor.pos * td.getStepping(), tb.cursor.line * 8, 4, 8);
		return true;
	}

	@Override
	public boolean keyUp(int keycode) {
		switch (keycode) {
		
		case Input.Keys.SHIFT_LEFT:
		case Input.Keys.SHIFT_RIGHT:
			mod.remove(Modifiers.SHIFT);
			break;
		case Input.Keys.CONTROL_LEFT:
		case Input.Keys.CONTROL_RIGHT:
			mod.remove(Modifiers.CTRL);
			break;
		default: return false;
		} 
		return true;
	}

	@Override
	public boolean keyTyped(char character) {
		System.out.println("Character: "+(int)character);
		if(character == 10)
		{
			tb.processSpecialKey(SpecialKeys.ENTER, mod);
		}
		else if(character == 8)
		{
			tb.processSpecialKey(SpecialKeys.BACKSPACE, mod);
		}
		else if(character == 127)
		{
			tb.processSpecialKey(SpecialKeys.DEL, mod);
		}
		else
		{
			tb.processKey(character, mod);
		}
		return true;
	}


	@Override
	public String getText() {
		return tb.getText();
	}


	@Override
	public EditorWidget setText(String text) {
		tb.setText(text);
		return this;
		
	}


	@Override
	public void setFocused(boolean focused) {
		this.focused = focused;
	}
}
