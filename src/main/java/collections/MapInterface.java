package collections;
import java.util.*;
public class MapInterface {

	public static void main(String[] args) { // takes key and value
		Map<Integer, String> map = new HashMap<>();
		
		map.put(1, "BMW");
		map.put(2, "Ferrari");
		map.put(3, "Mercides");
		//map.put(3, "Jaguar");// replaces the older value
		
		System.out.println(map.get(2));
		System.out.println(map.size());
		System.out.println(map.keySet());
		System.out.println(map.values());
		
		for (String i : map.values()) { // in for loop we can use methods here map.values(), map.keySet(), map.set().
			System.out.println(i);
		}
		
//		for(Map.Entry<Integer, String> i : map.entrySet()) {
//			System.out.println(i.getKey());
//		}
		
		
		

	}

}
