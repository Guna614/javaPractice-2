import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@SuppressWarnings("unused")
public class collectionEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> names = new ArrayList<>();
		names.add("guna");
		names.add("surya");
		
		System.out.println(names);
		names.set(1, "kumar");
		System.out.println("after"+ names);
		Collections.sort(names,  Collections.reverseOrder());
		System.out.println("des"+ names);
		
	}

}
