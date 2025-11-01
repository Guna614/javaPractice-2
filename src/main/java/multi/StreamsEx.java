package multi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@SuppressWarnings("unused")
public class StreamsEx {
	
	public static void main(String[] args) {
//		List<List<String>> names = Arrays.asList(Arrays.asList("guna"), Arrays.asList("surya"), Arrays.asList("kumar"), Arrays.asList("katakam"));
		List<Integer> nums = Arrays.asList(10, 20, 1, 12);
//		List<List<String>> names = Arrays.asList(Arrays.asList("guna", "surya", "kumar", "eat"));
//		names.stream().filter(s -> s.contains("e")).forEach(s -> System.out.println(s));
//		names.stream().map(m -> m.concat(" Engineer")).forEach(System.out::println);
//		System.out.println(names);
//		names.stream().flatMap(m -> m.stream()).forEach(System.out::println);
		
//		List<String>flatNames = names.stream().flatMap(m -> m.stream()).collect(Collectors.toList());
//		System.out.println(flatNames);
		
//to sort
		nums.stream().sorted().forEach(System.out::println);
	}
}
//filter filter out which contains something it specifies
