package day6;

public class GetEncap {
	static {
		System.out.println("Hello static");
	}
	
	public static void main(String[] args) {
		Encap cap = new Encap();
		cap.setNumber(100);
		int number = cap.getNumber();
		System.out.println(number);
		System.out.println("This is main method");
		
		
//		final int hundred = 100;
//		//hundred = 500; // will see an error
//		System.out.println(hundred);
		
		
//		final void someMethod() { //this method cannot be over ridden if we use final key word
//			
//		System.out.println("final method cannot be overridden");
//		}
		
		
	}

}
