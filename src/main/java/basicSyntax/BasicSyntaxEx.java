package basicSyntax;
import java.util.Scanner;
//Topic: Basic Syntax
public class BasicSyntaxEx {

	public static void main(String[] args) {
		//Simple Java program
        System.out.println("Hello this is a simple java program");

        //Print an Integer Value
        int number = 42;
        System.out.println("The integer value is: " + number);

        //Command Line Arguments
        System.out.println("Command Line Arguments:");
        if (args.length == 0) {
        	System.out.println("No command line args provided");
        } else {
        	System.out.println("Command line args are: ");
        
        	for (int i = 0; i < args.length; i++) {
        		System.out.println("Argument " + (i + 1) + ": " + args[i]);
        	}
        }

        // Topic: Input Handling using Scanner
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String inputString = scanner.nextLine();
        System.out.println("You entered: " + inputString);

        System.out.print("Enter an integer: ");
        int inputInt = scanner.nextInt();
        System.out.println("You entered: " + inputInt);

        scanner.close();
    }

}
