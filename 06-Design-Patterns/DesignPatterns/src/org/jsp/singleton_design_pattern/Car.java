package org.jsp.singleton_design_pattern;

public class Car {
	private static Car car;
	private Car() {	
	}
	public static Car getCar() {
		if(car==null) {
			car=new Car();
		}
	return car;
	}
}

