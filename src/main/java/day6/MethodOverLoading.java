package day6;

public class MethodOverLoading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("This is main method");
		main(false);
		main(100);
		
		//run will see same method with different arguments, here overloading thr main method, this is compile time polymorphism
		//example is method overloading
	}
	public static void main(int args) {
		// TODO Auto-generated method stub
		System.out.println(args);
	}
	public static void main(boolean args) {
		// TODO Auto-generated method stub
		System.out.println(args);

	}
	
	
	

}
