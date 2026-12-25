package org.jsp;

import java.io.IOException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
@WebServlet(urlPatterns="./demo",loadOnStartup=-1)



public class MyServlet extends GenericServlet{

	public MyServlet() {
		System.out.println("Instandtistion");
	}
	
	public void init() throws ServletException{
		System.out.println("initialization");
	}

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
	}
	
	public void destroy() {
		System.out.println("Destroy");
	}

}
