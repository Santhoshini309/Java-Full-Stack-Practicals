package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MobileDriver {
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("one.xml");
		System.out.println(context.getBean(Mobile.class));
		System.out.println(context.getBean(Laptop.class));
		System.out.println(context.getBean(Battery.class));
		
	}

}
