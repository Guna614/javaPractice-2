package practiceEncapsulation;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LambdExample {
	public Comparable<Integer> methods() {
		return  (b)->{
			return new Integer(20).compareTo(b);
		};
	}
//	class IntegerEx implements Comparable<Integer>{
//
//		@Override
//		public int compareTo(Integer o) {
//			// TODO Auto-generated method stub
//			return 0;
//		}
//		
//	}
	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>(List.of(10,25,432234,5329,16));
		Stream<Integer> stream = l.stream();
		stream.filter(e->{
			return e%2==0;
		}).forEach(e->System.out.println(e));
		
	}
}
