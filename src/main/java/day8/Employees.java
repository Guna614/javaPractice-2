package day8;

public class Employees implements Comparable<Employees> {


		int employeeId;
		String employeeName;
		String role;
		
		public Employees(int employeeId, String employeeName, String role) {
			this.employeeId = employeeId;
			this.employeeName = employeeName;
			this.role = role;
		}
		
		public int compareTo(Employees emp) {
			return -this.employeeName.compareTo(emp.employeeName);
		}
		

	    public int compareTo1(Employees emp) {
	        return Integer.compare(this.employeeId, emp.employeeId); // Sort by ID
	    }

		@Override
		public String toString() {
			return "Employees[employeeId=" + employeeId +", employeeName=" + employeeName+ ", role=" + role+"]";
		}
	

}
