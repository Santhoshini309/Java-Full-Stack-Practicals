package org.jsp.singleton_design_pattern;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionManager {
	private static Connection connection;

	private ConnectionManager() {

		String url = "jdbc:mysql://localhost:3306/yourx_e10";
		String username = "root";
		String password = "root";
		try {
			connection = DriverManager.getConnection(url, username, password);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static Connection getConnection() {
		if (connection == null) {
			new ConnectionManager();
		}
		return connection;
	}

}
