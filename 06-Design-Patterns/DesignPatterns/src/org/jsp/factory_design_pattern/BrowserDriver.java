package org.jsp.factory_design_pattern;

public class BrowserDriver {
	public static void main(String[] args) {
		Browser browser=BrowserFactory.createBrowser("brave");
		browser.openBrowser();
	}

}
