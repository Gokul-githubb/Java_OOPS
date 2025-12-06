package StaticExample;

public class Human {
	int age;
	String name;
	int salary;
	boolean married;
	static long population;

	

	public Human(int age, String name, int salary, boolean married) {
		//super();
		this.age = age;
		this.name = name;
		this.salary = salary;
		this.married = married;
		Human.population+=1;
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

	}

}
