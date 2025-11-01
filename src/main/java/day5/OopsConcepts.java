package day5;

public class OopsConcepts {
    // Static methods
    public static int add(int a, int b) {
        return a + b;
    }

    public static int sub(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        // Directly calling static methods using class name
    	@SuppressWarnings("unused")
		OopsConcepts ad = new OopsConcepts();
        int result1 = OopsConcepts.add(10, 20);
        int result2 = OopsConcepts.sub(20, 10);

        System.out.println("Addition: " + result1);
        System.out.println("Subtraction: " + result2);
    }
}

