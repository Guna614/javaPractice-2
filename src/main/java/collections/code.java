package collections;

//import java.util.LinkedList;
import java.util.List;
import java.util.*;

public class code {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(30);
		list.add(40);
		list.add(50);
		list.add(70);
		list.add(20);
		list.add(90);
		list.add(80);
		list.add(100);
		list.add(60);
		
//		Scanner sc = new Scanner(System.in);
//		n = 10;
//		for (int i = 0; i < list.size(n); i++) {
//            list.add(i + 1, list.get(i));
//        }
//		System.out.println(list);
		
//		System.out.println(list.size());
		Collections.sort(list);
		System.out.println(list);
//		
//		for(int i: list) {
//			System.out.println(i);
//		}
		

	}

}
