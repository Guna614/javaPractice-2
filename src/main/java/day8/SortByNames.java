package day8;
import java.util.Comparator;
public class SortByNames implements Comparator<Employees>{
	public int compare(Employees one, Employees two) {
		return one.employeeName.compareTo(two.employeeName);
	}

}
