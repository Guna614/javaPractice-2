package cognizant.javaPrcatice;
import java.util.*;

public class Activity4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.println("My name: " + name + " and age: " + age);
        
        sc.close();
    }
}
