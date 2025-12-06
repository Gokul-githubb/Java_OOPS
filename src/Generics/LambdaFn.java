package Generics;
import java.util.*;
import java.util.function.Consumer;

public class LambdaFn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list=new ArrayList<>();
		for(int i=0;i<5;i++) {
			list.add(i+1);
		}
		//list.forEach((item)-> System.out.print(item*2+" "));
        Consumer<Integer> c= (item)-> System.out.print(item*2+" ");
        list.forEach(c);
        Operation sum=(a,b)->a+b;
        Operation sub=(a,b)->a-b;
        Operation prod=(a,b)->a*b;
        LambdaFn calc=new LambdaFn();
        System.out.println(calc.operate(10, 10, prod));
        System.out.println(calc.operate(10, 10, sum));
        System.out.println(calc.operate(10, 10, sub));
	}
	private int operate(int a,int b,Operation op) {
		return op.operation(a,b);
	}
	

}
interface Operation{
	int operation(int a,int b);
}
