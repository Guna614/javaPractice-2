package day4;
import java.util.*;
public class Activity6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter day");
		String day = sc.nextLine();
		
		switch(day) {
			case "monday":
				System.out.println("Teams meet 1");
				break;
			case "tuesday":
				System.out.println("Teams meet 2");
			case "wednesday":
				System.out.println("Teams meet 3");
				break;
			case "thursday":
				System.out.println("Teams meet 4");
				break;
			case "friday":
				System.out.println("Teams meet 5");
				break;
			case "saturday":
				System.out.println("tecstak work");
				break;
			case "sunday":
				System.out.println("take rest");
				break;
			default:
				System.out.println("Practice more");
		}
		sc.close();

	}

}
