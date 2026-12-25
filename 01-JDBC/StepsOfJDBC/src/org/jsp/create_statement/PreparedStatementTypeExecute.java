package org.jsp.create_statement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PreparedStatementTypeExecute {
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/yourx_e10";
			String user="root";
			String password="root";
			Connection connection=DriverManager.getConnection(url,user,password);
			String sql="INSERT INTO users VALUES(?,?,?,?,?)";
			
			
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setInt(1,104);
			preparedStatement.setString(2,"Lakshman");
			preparedStatement.setString(3,"Lakshman@gmail.com");
			preparedStatement.setString(4,"Lakshman@12345");
			preparedStatement.setLong(5, 7777777777L);
			
			
			System.out.println(preparedStatement.execute());
		}
			
		catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}








/*
 1. Why is PreparedStatement faster?

Suppose you want to insert 100 students into a database.

Using Statement
Statement st = connection.createStatement();

st.executeUpdate("INSERT INTO users VALUES (101, 'Ravi')");
st.executeUpdate("INSERT INTO users VALUES (102, 'Ram')");
st.executeUpdate("INSERT INTO users VALUES (103, 'Raj')");

Each time, you construct a new SQL query. The database may need to parse and prepare each query again.

Using PreparedStatement
String sql = "INSERT INTO users VALUES (?, ?)";

PreparedStatement ps = connection.prepareStatement(sql);

ps.setInt(1, 101);
ps.setString(2, "Ravi");
ps.executeUpdate();

ps.setInt(1, 102);
ps.setString(2, "Ram");
ps.executeUpdate();

ps.setInt(1, 103);
ps.setString(2, "Raj");
ps.executeUpdate();

Here, you prepare the SQL statement once and reuse it with different values.

Why can it be faster?

The query structure can be prepared once and reused.
Repeated parsing and preparation overhead may be reduced.
The actual performance improvement depends on the database and JDBC driver.

Important: PreparedStatement is not guaranteed to be faster for every query.

2. Why is PreparedStatement more secure?

Consider a login form where a user enters a username and password.

Using Statement (unsafe approach)
String username = "admin";
String password = "' OR '1'='1";

String sql = "SELECT * FROM users WHERE username = '" 
             + username + "' AND password = '" + password + "'";

Statement st = connection.createStatement();
st.executeQuery(sql);

Because the input is concatenated directly into the SQL string, a malicious user can manipulate the query's meaning.

For example, an input containing SQL syntax such as ' OR '1'='1 can alter the condition.

This is called SQL injection.

Using PreparedStatement (safer approach)
String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

PreparedStatement ps = connection.prepareStatement(sql);

ps.setString(1, username);
ps.setString(2, password);

ps.executeQuery();

Here, the database treats the supplied values as data rather than SQL code.

Even if a user enters:

' OR '1'='1

it is treated as a string value instead of being executed as part of the SQL query.

Therefore, the input cannot change the query structure through that parameter.

Important: In real applications, passwords should be stored as secure password hashes and verified using a suitable password-hashing library, not compared or stored as plain text.
 */
 