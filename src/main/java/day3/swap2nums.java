package day3;
import java.util.*;
public class swap2nums {
	public static void main(String[] args) {
		try (/*
				Scanner sc = new Scanner(System.in);
				int num1 = sc.nextInt();
				int num2 = sc.nextInt();
				int temp = num1;
				num1 = num2;
				num2 = temp;
				System.out.println(num1+" "+num2);
				*/
				/*
				Scanner sc = new Scanner(System.in);
				int num1 = sc.nextInt();
				int num2 = sc.nextInt();
				num1 = num1 + num2;
				num2 = num1 - num2;
				num1 = num1 - num2;
				System.out.println(num1+" "+num2);
				*/
		Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter number 1");
			int num1 = sc.nextInt();
			System.out.println("Enter number 1");
			int num2 = sc.nextInt();
			
			num1 = num1 ^ num2;
			num2 = num1 ^ num2;
			num1 = num1 ^ num2;
			System.out.println(num1 + " " + num2);
		}
	}

}
