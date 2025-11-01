package cognizant.javaPrcatice;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	int sum = add(2,3);
    	int difference = sub(3,2);
    	System.out.println(sum);
    	System.out.println(difference);
    }
    public static int add(int a, int b){
    	return a + b;
    }
    public static int sub(int a, int b) {
    	return a - b;
    }
}
