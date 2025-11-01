package polymorphism;

public class Adder {
	int a = 10, b =20, c = 30;
	
	void add() { //1
		System.out.println(a+b);
	}
	
	void add(int a, double b) {//2
		System.out.println(a+b);
	}
	
	void add(int a, int b, int c) { //different size//3
		System.out.println("Method 3: "+a+b+c);
	}
	
	void add(double a, double b, double c) { //diff parameters//4
		System.out.println("Method 4 "+a+b+c);
	}
	
	void add(double b, int a) { //different order//5
		System.out.println("Method 5 "+a+b);
	}

}
