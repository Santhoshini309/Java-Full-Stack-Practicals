package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class StudentDriver {
	public static void main(String[] args) {
		ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		System.out.println(context.getBean(Student.class));
		
		
		AnnotationConfigApplicationContext configApplicationContext=(AnnotationConfigApplicationContext)context;
		configApplicationContext.close();
				
	}

}
