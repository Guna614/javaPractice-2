package day8;

import java.util.Comparator;

public class SortById implements Comparator<Employees> {
    public int compare(Employees one, Employees two) {
        return Integer.compare(one.employeeId, two.employeeId); // Ascending by ID
    }
    
}
