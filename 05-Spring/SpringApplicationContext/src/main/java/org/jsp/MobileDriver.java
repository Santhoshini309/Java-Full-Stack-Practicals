package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MobileDriver {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("mobile.xml");
		Mobile mobile1 = (Mobile) context.getBean("m1");
		System.out.println(mobile1);
		Mobile mobile2 = (Mobile) context.getBean("m2");
		System.out.println(mobile2);
		
		Laptop laptop=context.getBean(Laptop.class);
		System.out.println(laptop);
		
		Battery battery=context.getBean(Battery.class);
		System.out.println(battery);
	}

}
