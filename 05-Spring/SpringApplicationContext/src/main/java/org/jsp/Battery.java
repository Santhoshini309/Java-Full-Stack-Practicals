package org.jsp;

public class Battery {
	private String brandName;
	private int capacity;
	private double cost;

	public String getBrandName() {
		return brandName;
	}

	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public double getCost() {
		return cost;
	}

	public void setCost(double cost) {
		this.cost = cost;
	}

	@Override
	public String toString() {
		return "Battery [brandName=" + brandName + ", capacity=" + capacity + ", cost=" + cost + "]";
	}

}
