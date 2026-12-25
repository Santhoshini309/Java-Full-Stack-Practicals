package org.jsp;

public class Marker {
	private String brandName;
	private int id;

	public String getBrandName() {
		return brandName;
	}

	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "Marker [brandName=" + brandName + ", id=" + id + "]";
	}
	
	
}
