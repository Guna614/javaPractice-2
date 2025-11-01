package collections;
import java.util.*;

public class IteratorEx {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(100);
        list.add(200);
        list.add(300);

        Iterator<Integer> it = list.iterator(); 

        while (it.hasNext()) {
            Integer value = it.next();
            System.out.println(value);
        }
    }
}
