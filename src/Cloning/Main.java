package Cloning;
import java.util.*;

public class Main {

	public static void main(String[] args) throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		Human h1=new Human(22,"Gokul");
//		Human h2=new Human(h1);
//		System.out.println(h2.age+" "+h2.name);
		Human h2=(Human)h1.Clone();
		System.out.println(h2.age+" "+h2.name);
	
		System.out.println(Arrays.toString(h2.arr)); //[1, 2, 3, 4, 5]
		h2.arr[0]=100;
		System.out.println(Arrays.toString(h1.arr)); //[100, 2, 3, 4, 5] '''Changes Done to Original Copy of Object (Shallow Copy) '''
		System.out.println(Arrays.toString(h2.arr));
	}

}
