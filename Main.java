package com.steyreaoType;

import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;



public class Main {
public static void main(String[] args) {
	System.out.println("==============================");
	ApplicationContext c=new ClassPathXmlApplicationContext("steyreo.xml");
	Student bean = c.getBean("stud",Student.class);
	
	System.out.println(bean);
	System.out.println(bean.getAddress());
	System.out.println(bean.getAddress().getClass().getName());
}
}
