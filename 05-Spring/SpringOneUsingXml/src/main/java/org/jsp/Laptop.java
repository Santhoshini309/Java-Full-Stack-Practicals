package org.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Laptop {
	private String brandName;
	private int ram;
	private int rom;

	public String getBrandName() {
		return brandName;
	}

	@Value("Lenovo")
	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}

	public int getRam() {
		return ram;
	}

	@Value("16")
	public void setRam(int ram) {
		this.ram = ram;
	}

	public int getRom() {
		return rom;
	}

	@Value("512")
	public void setRom(int rom) {
		this.rom = rom;
	}

	@Override
	public String toString() {
		return "Laptop [brandName=" + brandName + ", ram=" + ram + ", rom=" + rom + "]";
	}

}
