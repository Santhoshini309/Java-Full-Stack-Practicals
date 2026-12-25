package org.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component
public class Battery {
	private String brandName;
	private double capacity;
	private double cost;

	// autowire applicable to all variables in constructor and autowired applicable
	// for one variable
	public Battery(@Value("Samsung") String brandName, @Value("800") double capacity, @Value("1024") double cost) {
		super();
		this.brandName = brandName;
		this.capacity = capacity;
		this.cost = cost;

	}

	@Override
	public String toString() {
		return "Battery [brandName=" + brandName + ", capacity=" + capacity + ", cost=" + cost + "]";
	}

}
