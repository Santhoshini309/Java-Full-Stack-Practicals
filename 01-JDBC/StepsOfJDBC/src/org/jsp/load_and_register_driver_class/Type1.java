package org.jsp.load_and_register_driver_class;
import java.sql.DriverManager;
import java.sql.SQLException;
import com.mysql.cj.jdbc.Driver;

public class Type1 {
	public static void main(String[] args) {
		try {
			Driver driver=new Driver();
			DriverManager.registerDriver(driver);
			System.out.println("Loading and Register Successful");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}			
	}
}




//Internal working:
//1. Java creates an object of the MySQL driver using new.
//2. That object is passed to registerDriver().
//3. DriverManager receives the driver object.
//4. DriverManager registers the driver.
//5. Now Java can use that driver to connect to the database.
//In simple words: We create the driver object and directly give it to DriverManager for registration.