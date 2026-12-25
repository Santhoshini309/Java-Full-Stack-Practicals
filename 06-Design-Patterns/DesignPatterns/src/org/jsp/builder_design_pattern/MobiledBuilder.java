package org.jsp.builder_design_pattern;

public class MobiledBuilder {
	private int id;
	private String brandName;
	private int ram;
	private int rom;

	public int getId() {
		return id;
	}

	public MobiledBuilder setId(int id) {
		this.id = id;
		return this;
	}

	public String getBrandName() {
		return brandName;
	}

	public MobiledBuilder setBrandName(String brandName) {
		this.brandName = brandName;
		return this;
	}

	public int getRam() {
		return ram;
	}

	public MobiledBuilder setRam(int ram) {
		this.ram = ram;
		return this;
	}

	public int getRom() {
		return rom;
	}

	public MobiledBuilder setRom(int rom) {
		this.rom = rom;
		return this;
	}
	public Mobile build() {
		Mobile mobile=new Mobile();
		mobile.setId(this.id);
		mobile.setBrandName(this.brandName);
		mobile.setRam(this.ram);
		mobile.setRom(this.rom);
		return mobile;
	}
}
