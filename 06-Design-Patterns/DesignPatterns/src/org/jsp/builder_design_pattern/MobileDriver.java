package org.jsp.builder_design_pattern;

public class MobileDriver {
	public static void main(String[] args) {
		Mobile mobile1=new MobiledBuilder().setId(8).setBrandName("Apple").setRam(8).setRom(128).build();
		Mobile mobile2=new MobiledBuilder().setId(8).setBrandName("Samsung").setRam(16).setRom(526).build();
		
		System.out.println(mobile1);
		System.out.println(mobile2);
	}

}
