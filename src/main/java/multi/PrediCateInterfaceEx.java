package multi;

import java.util.function.Predicate;
public class PrediCateInterfaceEx{
//public class PrediCateInterfaceEx implements Predicate<Integer> {
//	
//	public boolean test(Integer number) {
//		return number % 2 == 0;
//	}
	public static void main(String[] args) {
//		Predicate<Integer> p = (Integer number) -> number % 2 == 0; // method one
		Predicate<Integer> p = (Integer number) -> { // method 2
			return number % 2 == 0;
		};
		System.out.println(p.test(10));
	}

}

// () -> {} this is how we write lambda functionn{} optional
// this is more direct and one line solution for predicate Interface
