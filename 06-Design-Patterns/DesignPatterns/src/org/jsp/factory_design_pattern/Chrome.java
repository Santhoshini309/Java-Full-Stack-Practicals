package org.jsp.factory_design_pattern;

public class Chrome implements Browser {
	String name = "Chrome";
	String version = "2.3.4";

	@Override
	public void openBrowser() {
		System.out.println("Opening Browser :" + name);

	}

}
