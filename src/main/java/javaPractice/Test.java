package javaPractice;

public class Test {
	
	int number = 200;
	
	//call by value
	void method1(int number) {// here we passed primitive
		number = number + 10;
		System.out.println(number);		
	}
	
	//call by reference/ object
	void method2(Test t) { // here we are passing the test type of objects
		t.number = t.number+ 10;
		System.out.println("this is value in the method " + t.number);
	}
}
