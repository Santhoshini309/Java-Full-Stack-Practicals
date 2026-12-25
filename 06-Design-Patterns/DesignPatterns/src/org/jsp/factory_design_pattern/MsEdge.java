package org.jsp.factory_design_pattern;

public class MsEdge implements Browser {
	String name = "Microsoft";
	String version = "7.3.4";

	@Override
	public void openBrowser() {
		System.out.println("Opening Browser :" + name);

	}

}
