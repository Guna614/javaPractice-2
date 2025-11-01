package simpleCodes;

import java.util.*;
public class CheckPrimes {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     
     System.out.print("Enter how many number you want to enter? :");
     int count = sc.nextInt();
     
     for (int k = 1; k <= count; k++){
         System.out.print("Enter the " +k+" number: ");
         int n = sc.nextInt();
         boolean isPrime = true;
         
         if(n <= 1){
             isPrime = false;
         } else {
             for(int i = 2; i <= n / 2; i++) {
                 if(i % 2 == 0) {
                     isPrime = false;
                     break;
                 }
             }
         }
         
         if(isPrime) {
             System.out.println(n + " is Prime number");
         } else {
             System.out.println(n + " is not a Prime number");
         }
     }
     sc.close();
 }
}