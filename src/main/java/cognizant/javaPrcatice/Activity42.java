package cognizant.javaPrcatice;
import java.util.*;

public class Activity42 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter principal amount: ");
        float principal = scanner.nextFloat();

        System.out.print("Enter rate of interest: ");
        float r = scanner.nextFloat();

        System.out.print("Enter time in year: ");
        float t = scanner.nextFloat();

        System.out.println( "SI = "+(double)(principal * t * r) / 100);
        
        scanner.close(); 
    }
}
