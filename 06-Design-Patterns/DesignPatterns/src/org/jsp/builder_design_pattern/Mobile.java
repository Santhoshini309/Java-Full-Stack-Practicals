package org.jsp.builder_design_pattern;

public class Mobile {
	private int id;
	private String brandName;
	private int ram;
	private int rom;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getBrandName() {
		return brandName;
	}
	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}
	public int getRam() {
		return ram;
	}
	public void setRam(int ram) {
		this.ram = ram;
	}
	public int getRom() {
		return rom;
	}
	public void setRom(int rom) {
		this.rom = rom;
	}
	@Override
	public String toString() {
		return "Mobile [id=" + id + ", brandName=" + brandName + ", ram=" + ram + ", rom=" + rom + "]";
	}
	
	
}
