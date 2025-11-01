package day4;
import java.util.*;
public class ifstmt {
	@SuppressWarnings("resource")// need to learn these in java, this is here actually used to remove the warning shown by sc
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int marks = sc.nextInt();
		
		if(marks >= 80) {
			System.out.println("A, Distinction");
		} else if(marks >= 60 && marks < 80) {
			System.out.println("B, Good");
		} else if(marks > 40 && marks < 60) {
			System.out.println("C, Pass");
		} else {
			System.out.println("Student Failed");
		}
	}
}
