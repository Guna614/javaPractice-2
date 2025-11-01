package day7;
import java.util.*;

public class Activity17 {

	public static void main(String[] args) {
		Set<String> members = new HashSet<>();
		members.add("sairam");
		members.add("guna");
		members.add("vinay");
		members.add("yaswanth");
		members.add("phani");
		
		System.out.println("Members avail" + members);
		
		members.remove("phani");
	    System.out.println("After removal: " + members);

	    String person = "guna";
		if (members.contains(person)) {
			System.out.println(person + "is an active member.");
		} else {
		    System.out.println(person + "is not an active member.");
		  }

		   	System.out.println("active members " + members.size());
	}

}

