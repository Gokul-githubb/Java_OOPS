package Encapsulation;

public class Subclass extends PrivateSpecifier {
	

   
	public Subclass() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Subclass(int num, String name) {
		super(num, name);
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Subclass st=new Subclass();
		System.out.println(st.getNum());

	}

}
