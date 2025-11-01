package day5;

public class AdavanceCalculator extends OopsConcepts{

	
		int multiplication(int a, int b) {
			return a * b;
		}
		int division(int a, int b) {
			return a / b;
		}
		public static void main(String[] args) {
			AdavanceCalculator ad = new AdavanceCalculator();
			System.out.println(ad.multiplication(10, 20));
			System.out.println(ad.division(20, 10));
			System.out.println(OopsConcepts.add(20, 10));
			System.out.println(OopsConcepts.sub(20, 10));

			
		

	}

}
