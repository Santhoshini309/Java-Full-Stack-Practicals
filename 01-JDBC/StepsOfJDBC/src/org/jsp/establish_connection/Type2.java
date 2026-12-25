package org.jsp.establish_connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Type2 {
	public static void main(String[] args) {
		try {
			//Step 1
			Class.forName("com.mysql.cj.jdbc.Driver");
			//Step 2
			String url="jdbc:mysql://localhost:3306/yourx_e10";
			String user="root";
			String password="root";
			Connection connection=DriverManager.getConnection(url,user,password);
			System.out.println("Connected");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
	}
	}
}
