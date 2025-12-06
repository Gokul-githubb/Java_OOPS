package Encapsulation;

public class PrivateSpecifier {
	
	// private variables are not visible outside the class and can make visible by using getter and setters
	protected int num;
	String name;
	public PrivateSpecifier() {
		this.num = -1;
		this.name = null;
	}
	public int getNum() {
		return num;
	}
	public void setNum(int num) {
		this.num=num;
	}
	public PrivateSpecifier(int num, String name) {
		super();
		this.num = num;
		this.name = name;
	}
	public static void main(String args[]) {
		PrivateSpecifier p=new PrivateSpecifier(40,"abc");
		System.out.println(p.num);
	}
	
}
