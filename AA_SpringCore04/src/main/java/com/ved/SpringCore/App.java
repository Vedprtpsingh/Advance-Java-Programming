package com.ved.SpringCore;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		
		 ClassPathXmlApplicationContext ac = new ClassPathXmlApplicationContext("bean.xml");
		 Controller controller = (Controller) ac.getBean("controller");
		 
		 
		 controller.doGet();
		 
		 controller.doPost();
	}
}


