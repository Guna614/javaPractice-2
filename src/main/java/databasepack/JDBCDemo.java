package databasepack;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;//for select query this is used

public class JDBCDemo {
	public static void main(String[] args){
		String username = "root";
		String password = "Guna@1823";
		String address = "jdbc:mysql://localhost:3306/qeapractice";
		//created a table
		@SuppressWarnings("unused")
		String createTable = "create table qeapracticetable (employee_id INT AUTO_INCREMENT PRIMARY KEY, employee_name VARCHAR(50), employee_role VARCHAR(20))";
		//insterted values in to table, this is one way of inserting
		@SuppressWarnings("unused")
		String insertData = "insert into qeapracticetable(employee_name, employee_role) VALUES(?, ?)";
		String getData = "select * from qeapracticetable";
		
		try {
			//make connection to mysql db
			Connection connection = DriverManager.getConnection(address, username, password);
			//create a statement- used for create, insert, select etc.
			PreparedStatement prepareSt = connection.prepareStatement(getData);
			//other way to insert
//			prepareSt.setString(1,"katakam");
//			prepareSt.setString(2, "surya");
//			prepareSt.executeUpdate();
			ResultSet result = prepareSt.executeQuery();
			
			while (result.next()) {
				System.out.println(result.getString("employee_name") + " " + result.getString("employee_role"));
			}
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

}

//execute() for create
//executeUpdate() for insert
//executeQuery() for select
