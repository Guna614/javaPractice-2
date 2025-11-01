package day4;

public class Loops {
	public static void main(String[] args) {
		//For loop
//		for(int i = 0; i < 5; i++) { 
//			System.out.println(i);
//			if (i == 2) {
//				continue;
//			}
//		}
		//While loop
//		int i = 1;
//		while(i <= 5) {
//			System.out.println("Count: " +i);
//			i++;
//		}
		
		//Do while loop
//		int i = 1;
//		do {
//			System.out.println("count:" + i);
//			i ++;
//		} while(i <= 3);
		//Enhanced for loop
		int count = 0;
		int[] num = {1,2,3,4,5};
		for(int n: num) {
			System.out.println(n);
			count += 1;
		}
		System.out.println(count);
	}
}
