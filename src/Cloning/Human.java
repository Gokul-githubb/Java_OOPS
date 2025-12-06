package Cloning;

public class Human implements Cloneable {
	
	int age;
	String name;
	int[] arr;
	public Human(int age, String name) {
		super();
		this.age = age;
		this.name = name;
		this.arr= new int[]{1,2,3,4,5};
	}
//	public Human(Human other) {
//		this.age=other.age;
//		this.name=other.name;
//	}
	public Object Clone() throws CloneNotSupportedException {
		// shallow copy
		Human h2=(Human)super.clone(); // shallow copy;
		
		h2.arr=new int[h2.arr.length];
		System.arraycopy(this.arr, 0, h2.arr,0, h2.arr.length);  // Deep Copy
		return h2;       
	}
	
	

}
