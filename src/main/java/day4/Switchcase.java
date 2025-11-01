package day4;

public class Switchcase {
	public static void main(String[] args) {
		int day = 1;
		
		switch(day) {
		case 1:
			System.out.println("Monday");
			break;
		case 2:
			System.out.println("Tue");
			break;
		case 3:
			System.out.println("wed");
			break;
		case 4:
			System.out.println("thu");
			break;
		case 5:
			System.out.println("fri");
			break;
		case 6:
			System.out.println("sat");
			break;
		case 7:
			System.out.println("sunday");
			break;
		default:
			System.out.println("no more days other then the seven available, if there are more are going to be added i will update here");
		}
	}
	
}
