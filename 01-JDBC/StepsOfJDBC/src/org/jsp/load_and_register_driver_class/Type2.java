package org.jsp.load_and_register_driver_class;
public class Type2 {
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Loading and Register Successful");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}			
	}
}







//Internal working:
//1. Java reads the driver class name.
//2. It loads the driver class into JVM memory.
//3. The driver's static block executes automatically.
//4. The static block registers the driver with DriverManager.
//5. Now Java is ready to connect to the database.
//In simple words: We tell Java to load the driver. Once loaded, it automatically registers itself with DriverManager.