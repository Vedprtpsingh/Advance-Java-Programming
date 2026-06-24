package com.ved.SpringCore;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

	public static void main(String[] args) {

		ClassPathXmlApplicationContext ac = new ClassPathXmlApplicationContext("bean.xml");

		Controller controller = ac.getBean("controller", Controller.class);

		System.out.println("----------------library---------------");
		controller.displayLibrary();
		
		System.out.println("----------------Book---------------");
		controller.displayBook();
		
        System.out.println("Exit");
		ac.close();
	}
}