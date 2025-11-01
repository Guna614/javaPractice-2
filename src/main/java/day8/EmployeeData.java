package day8;

import java.util.*;

public class EmployeeData {

	public static void main(String[] args) {
		Employees empOne = new Employees(10, "A-jin wo sung", "Developer");//object created
		Employees empTwo = new Employees(0,  "B-naruto uzumaki", "Tester");
		Employees empThree = new Employees(5, "C-light yagame", "Engineer");
		
		
		List<Employees> emplist = Arrays.asList(empOne, empTwo, empThree);
//		Collections.sort(emplist);
//		System.out.println(emplist);
		Collections.sort(emplist, new SortById());//implemented sort by Ids
		System.out.println(emplist);
		for(Employees emp : emplist) {
			System.out.println(emp);
		}
		
		Collections.sort(emplist, new SortByNames());//implemented sort by Names
		System.out.println(emplist);
		for(Employees emp : emplist) {
			System.out.println(emp);
		}
		
		Collections.sort(emplist, new SortByRole());// sort by roles
		System.out.println(emplist);
		for(Employees emp : emplist) {
			System.out.println(emp);
		}

//		List<Employees> empList = new ArrayList<>();
//        empList.add(empOne);
//        empList.add(empTwo);
//        empList.add(empThree);
//
//        Collections.sort(empList);
//
//        for (Employees emp : empList) {
//            System.out.println(emp);
//        }

		
	}

}
