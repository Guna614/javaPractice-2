package javaPractice;

public class CallByReference {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Test test2 = new Test();
		test2.number = 200;
		
		System.out.println("Value before Method " + test2.number);
		
		test2.method2(test2);
		System.out.println("Value after Method " + test2.number);
	}

}
