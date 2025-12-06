package Inhertiance;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Box b=new Box(10.0,7.0,5.0);
		Box b1=new Box(b);
		BoxWeight b3=new BoxWeight(b,2.0);
		System.out.println(b3.l+" "+b3.b+" "+b3.w+" "+b3.weight);

	}

}
