package collections;

import java.util.*;

public class ListExample {

	public static void main(String[] args) {
		//List<Integer> list = new ArrayList<>();
		List<Integer> list = new LinkedList<>();
		list.add(30);
		list.add(10);
		list.add(20);
		list.add(null);
		list.add(null);
		
		list.set(0, 40);
		
		list.remove(2);
		
//		Collections.sort(list);
		
//		list.clear();
		
		System.out.println(list.contains(20));
		System.out.println(list);
		
		Iterator<Integer> it = list.iterator();
		
		while(it.hasNext()) {
			Integer value = it.next();
			System.out.println(value);
		}
		
	}

}

//wrapper class for Int - Integer
//boolean -> Boolean
//float -> Float
//array list is backed by dynamic array
//each array list has a default length
//but array is fixed