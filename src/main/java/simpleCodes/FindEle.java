package simpleCodes;

//Online Java Compiler
//Use this editor to write, compile and run your Java code online

public class FindEle {
 public static void main(String[] args) {
     int[] n = {10, 2, 4, 51, 6};
     
     for (int i = 0; i < n.length - 1; i++){
         for(int j = i + 1; j < n.length; j++){
            
     
     
             if(n[i] < n[j]){
                 int temp = n[i];
                 n[i] = n[j];
                 n[j] = temp;
             }
         }
     }
     for(int i: n){
         System.out.println(i);
     }
     System.out.println(n.length);
     System.out.println("the number is: " + n[1]);
 }
}