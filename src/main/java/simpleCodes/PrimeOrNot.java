package simpleCodes;

//Online Java Compiler
//Use this editor to write, compile and run your Java code online
import java.util.Scanner;
public class PrimeOrNot {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter the number: ");
     int n = sc.nextInt();
     boolean isPrime = true;
     
     if (n <= 1){
         isPrime = false;
     } else {
         for (int i = 2; i <= n / 2; i++){
             if(i % 2 == 0) {
                 isPrime = false;
                 break;
             }
         }
     }
     if(isPrime) {
         System.out.println(n +" is prime Number");
     } else {
         System.out.println(n +" is not a prime Number");
     }
 }
}