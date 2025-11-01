package day8;
import java.util.Comparator;

public class SortByRole implements Comparator<Employees>{
	public int compare(Employees One, Employees Two) {
		return One.role.compareTo(Two.role);
	}
	

}
