package AbstractClass;

public abstract class Parent {
   public abstract void Career();
   public abstract void age();
   
   void hello() {
	   System.out.println("Hello");

   }
   static void greet() {
	   System.out.println("Welcome");
   }
   
   // abstract class can have normal and static methods but can't be static abstract class or final abstract class.
   // as abstract classes are meant to be override by sub classes.
}
