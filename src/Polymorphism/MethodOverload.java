package Polymorphism;

public class MethodOverload {
	
	int sum(int a,int b) {
		return a+b;
	}
	
	int sum(int a,int b,int c) {
		return a+b+c;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodOverload m=new MethodOverload();
		System.out.println(m.sum(1,2));
		System.out.println(m.sum(1,2,3));

	}

}
