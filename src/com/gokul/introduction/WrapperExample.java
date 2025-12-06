package com.gokul.introduction;

public class WrapperExample {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WrapperExample w=new WrapperExample();
		A a;
		for(int i=0;i<10000000;i++) {
			a=w.new A("Gokul");
		}
		
	}
	class A{
		final int num=10;
		String name;
		public A(String name){
			this.name=name;
		}
	
    protected void finalize() throws Throwable{
    	System.out.println("Object is Destroyed");
    }
	}
    
	


}
