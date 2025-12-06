package StaticExample;

public class StaticBlock {
	// static methods does n't depend on object/ instance
	static int a=5;
	static int b;
	 // static block will run only once at the time of first object being created or when class is loaded for the first time.
	static{ 
		System.out.println("I am in Static block");
		b=a*5;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StaticBlock st=new StaticBlock();
		System.out.println(st.a+" "+st.b);
		b+=5;
		StaticBlock st1=new StaticBlock();
		System.out.println(st1.a+" "+st1.b);
	}

}
