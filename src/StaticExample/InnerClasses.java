package StaticExample;

public class InnerClasses {
	// outer classes can't be static whereas inner classes can be static.
	// static test class is not depend on outer class object
 static class Test{
	  String name;
	  public Test(String name){
		  this.name=name;
	  }
  
 @Override
  public String toString() {
	 return name;
 }
 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test a=new Test("Gokul");
		Test b=new Test("Ram");
		System.out.println(a);

	}

}

