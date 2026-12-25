package org.jsp;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class MobileDriver {
	public static void main(String[] args) {
//		Mobile mobile=new Mobile();
		Resource resource= new ClassPathResource("yourx.xml");
		BeanFactory beanFactory=new XmlBeanFactory(resource);
		System.out.println(beanFactory.getBean(Mobile.class));
		System.out.println(beanFactory.getBean("mobile"));
	}
}
