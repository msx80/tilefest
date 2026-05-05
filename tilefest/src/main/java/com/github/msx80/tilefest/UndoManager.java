package com.github.msx80.tilefest;

import java.util.ArrayDeque;
import java.util.Deque;

public class UndoManager<T, I> 
{

	int maxSize = 10;
	
	Deque<I> undos = new ArrayDeque<I>();
	Deque<I> redos = new ArrayDeque<I>();
	
	ThrowingFunction<T, I> serializer;
	ThrowingFunction<I, T> deserializer;
	
	public UndoManager(int maxSize, ThrowingFunction<T, I> serializer, ThrowingFunction<I, T> deserializer) {
		super();
		this.maxSize = maxSize;
		this.serializer = serializer;
		this.deserializer = deserializer;
	}

	public void record(T state) throws Exception {
		undos.push(serializer.apply(state));
		if(undos.size()>maxSize)
			undos.removeLast();
		redos.clear();
		System.out.println("There are now "+undos.size()+" undos.");
	}
	
	public T undo(T currentState) throws Exception {
		if (undos.isEmpty())
		{
			return null;
		}
		else
		{
			redos.push(serializer.apply(currentState));
			T res = deserializer.apply( undos.pop() );
			return res;
		}
	}
	
	public T redo(T currentState) throws Exception
	{
		if(redos.isEmpty()) return null;
		I val = redos.pop();
		undos.push(serializer.apply(currentState));
		return deserializer.apply( val  );
	}

	public static UndoManager<String, String> ofStrings(int maxSize)
	{
		return new UndoManager<>(maxSize, i->i, i->i);
	}
	
}
