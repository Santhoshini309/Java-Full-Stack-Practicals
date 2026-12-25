package org.jsp.create_statement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ExecuteUpdateVariable {
	public static void main(String[] args) {
		try {
			//Step 1
			Class.forName("com.mysql.cj.jdbc.Driver");
			//Step 2
			String url="jdbc:mysql://localhost:3306/yourx_e10";
			String user="root";
			String password="root";
			Connection connection=DriverManager.getConnection(url,user,password);
			//Step 3
			Statement statement = connection.createStatement();
			String sql="INSERT INTO users VALUES(103,'Hanuman','hanuman@gmail.com','Hanuman@143',11)";
//			String sql="UPDATE users SET email='ram.sita@gmail.com' WHERE id=101";
//			String sql="SELECT * FROM users";
//			String sql="DELETE FROM users WHERE id=101";
			
			
			System.out.println(statement.executeUpdate(sql));
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
	}
	}
}
