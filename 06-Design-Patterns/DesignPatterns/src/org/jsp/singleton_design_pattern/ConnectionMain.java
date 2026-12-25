package org.jsp.singleton_design_pattern;

public class ConnectionMain {

	public static void main(String[] args) {
		System.out.println(ConnectionManager.getConnection());
		System.out.println(ConnectionManager.getConnection()); 
	}
}
