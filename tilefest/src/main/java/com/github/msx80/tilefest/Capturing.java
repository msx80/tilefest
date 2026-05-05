package com.github.msx80.tilefest;

public interface Capturing {

	
	public void run() throws Exception;
	
	public static Runnable of(Capturing c)
	{
		return new Runnable() {
			
			@Override
			public void run() {
				try {
					c.run();
				} catch (Exception e) {
					throw new RuntimeException(e);
				}
				
			}
		};
	}

}
