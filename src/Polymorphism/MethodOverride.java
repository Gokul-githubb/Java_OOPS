package Polymorphism;

public class MethodOverride {
	public static class Bike{
		void run() {
			System.out.println("Parent Class");
		}
	}
	public static class Honda extends Bike{
		void run() {
			System.out.println("child Class");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bike b=new Honda();
		b.run();
	}

}
