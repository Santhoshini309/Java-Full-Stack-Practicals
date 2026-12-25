package org.jsp.factory_design_pattern;

public class Brave implements Browser {
	String name = "Brave";
	String version = "3.3.4";

	@Override
	public void openBrowser() {
		System.out.println("Opening Browser :" + name);

	}

}
