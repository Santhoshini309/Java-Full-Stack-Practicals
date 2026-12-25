package org.jsp.create_statement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StatementTypeExecuteQuery {
	public static void main(String[] args) {
		Connection connection = null;
		Statement statement = null;
		ResultSet set = null;
		try {
			// Step 1
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Step 2
			String url = "jdbc:mysql://localhost:3306/yourx_e10";
			String user = "root";
			String password = "root";
			connection = DriverManager.getConnection(url, user, password);
			// Step 3
			statement = connection.createStatement();
			String sql = "SELECT * FROM users";
			set = statement.executeQuery(sql);
			while (set.next()) {
				int id = set.getInt("id");
				String name = set.getString("name");
				System.out.println(id);
				System.out.println(name);
				System.out.println("========");
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				if (set != null) set.close();
				if (statement != null) statement.close();
				if (connection != null) connection.close();
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

}
