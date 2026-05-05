package com.github.msx80.tilefest;

public interface Tool 
{
	String name();
	void beginStroke(int x, int y);
	void continueStroke(int x, int y);
	void endStroke(int x, int y);
	
	
	
	
	public static final Tool NONE = new Tool() {
		
		@Override
		public void endStroke(int x, int y) {
			System.out.println("END "+x+","+y);
		}
		
		@Override
		public void continueStroke(int x, int y) {
			System.out.println("CONTINUE "+x+","+y);
		}
		
		@Override
		public void beginStroke(int x, int y) {
			System.out.println("BEGIN "+x+","+y);
		}

		@Override
		public String name() {
			
			return "No tool";
		}
	};
}
