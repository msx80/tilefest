package com.github.msx80.tilefest;

import java.util.Objects;

public class Coord {
	public final int x;
	public final int y;
	
	private Coord(int x, int y) {
		super();
		this.x = x;
		this.y = y;
	}
	
	public static Coord of(int x, int y)
	{
		return new Coord(x,y);
	}

	@Override
	public int hashCode() {
		return Objects.hash(x, y);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Coord other = (Coord) obj;
		return x == other.x && y == other.y;
	}
	@Override
	public String toString() {
		return x + "," + y;
	}

	
}
