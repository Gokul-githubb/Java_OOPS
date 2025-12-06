package Singleton;

public class Singleton {
	private Singleton(){
		
	}
	private static Singleton instance;
	
	public static Singleton getInstance() {
		if(instance==null) {
			return new Singleton();
		}
		return instance;
		
	}
}
