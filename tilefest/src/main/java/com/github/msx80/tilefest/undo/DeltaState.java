package com.github.msx80.tilefest.undo;

import java.util.function.BiFunction;

public class DeltaState<D, F> 
{
	D delta;
	F reference;
	
	public F resolve(BiFunction<D, F, F> applier)
	{
		F resolved = applier.apply(delta, reference);
		return resolved;
	}
	
}
