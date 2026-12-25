package org.jsp;

public class Laptop {
	private String brandName;
	private int ram;
	private int rom;
	private double cost;

	public Laptop(String brandName, int ram, int rom, double cost) {
		super();
		this.brandName = brandName;
		this.ram = ram;
		this.rom = rom;
		this.cost = cost;
	}

	@Override
	public String toString() {
		return "Laptop [brandName=" + brandName + ", ram=" + ram + ", rom=" + rom + ", cost=" + cost + "]";
	}

}
