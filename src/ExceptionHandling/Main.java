package ExceptionHandling;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=5;
		int b=0;
		try {
			System.out.println(divide(a,b));
			String name="Gokul";
			if(name.equals("Gokul")) {
				throw new Exception("Name is Gokul");
			}
		}	
		catch( MyException e) {
			System.out.println(e.getMessage());
		}
		catch( Exception e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("This will always execute");
		}
		

	}
	static int divide(int a,int b) throws ArithmeticException{
		if(b==0) {
			throw new ArithmeticException("Dont divide by zero");
		}
		return a/b;
	}
	

}
