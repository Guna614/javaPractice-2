package javaPractice;

public class callByValue {
	public static void main(String[]args) {
		Test test = new Test();
		int number = 100;
		System.out.println("Before the call "+number);
		
		test.method1(number);
		
		System.out.println("After the call " + number);
		
	}
}
