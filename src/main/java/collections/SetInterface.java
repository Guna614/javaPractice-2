package collections;

import java.util.*;

public class SetInterface {

	public static void main(String[] args) {
		Set<String> set = new HashSet<>();
		
		set.add("Java");
		set.add("Python");
		set.add("JavaScript");
		
		System.out.println(set);
		
		for(String i : set) {
			System.out.println(i);
		}

	}

}
