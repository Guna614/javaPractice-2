package day6;

//import java.io.FileNotFoundException;

import day7.CustomeException;

public class ExceptionHandling {

//		try {
//			int[] arr = {10,20,30};
//			System.out.println(arr[4]);
//			//FileReader reader = new FileReader("fannfkjnskjdsad");//compiler WONT ALLOW yOU TO RUN PROGRAM MEANS COMPILE TIME error
//		} 
//		catch (Exception e) {
//			System.out.println(e.getMessage());
//			
//		}
//		System.out.println("line no 14");
//		
//			
	//public static void main(String[] args) throws FileNotFoundException{
//		try {
//			abc();
//		} catch (FileNotFoundException f) {
//			System.out.println(f.getMessage());
//		} finally {
//			System.out.println("this is finally block");
//		}
//		
//	}
//	
//	static void abc() throws FileNotFoundException{
//		//FileReader read = new FileReader("ajfbajvb");//compiler telling this particular exception will be handled by further call
//		throw new FileNotFoundException("this is ex");
//		
	public static void main(String[] args) { //this is a custome execption.
		try {
		throw new CustomeException("This is custome exception");
		} catch (CustomeException c) {
			System.out.println(c);
		}
	}
}
