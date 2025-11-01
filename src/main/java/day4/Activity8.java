package day4;
import java.util.*;
public class Activity8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String correctPassword = "abcd@1234";
		int attempts = 0;
		
		while(attempts < 3) {
			System.out.println("Enter password: ");
			String enteredPassword = sc.nextLine();
			if (enteredPassword.equals(correctPassword)) {
				System.out.println("Login successful");
				break;
			} else {
				System.out.println("Wrong password");
			}
			attempts++;
		}
		sc.close();

	}

}
