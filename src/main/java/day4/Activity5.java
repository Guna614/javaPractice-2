package day4;

import java.util.Scanner;
public class Activity5 {

	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter your Age : ");
			int age = sc.nextInt();
			
			if (age < 5) {
				System.out.println("Free");
			}
			else if(age >= 5 && age <= 18) {
				System.out.println("50Rs");
			} else if(age >= 19 && age<= 60) {
				System.out.println("100Rs");
			}
			else {
				System.out.println("70Rs");
			}
		}
		
	}

}
