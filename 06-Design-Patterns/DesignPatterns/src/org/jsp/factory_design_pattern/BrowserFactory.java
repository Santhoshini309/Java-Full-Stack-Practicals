package org.jsp.factory_design_pattern;

public class BrowserFactory {
	public static Browser createBrowser(String name) {
		switch (name) {
		case "chrome":
			return new Chrome();
		case "brave":
			return new Brave();
		case "msedge":
			return new MsEdge();
		default:
			throw new RuntimeException("No Browser Provider Found");
		}
	}

}
