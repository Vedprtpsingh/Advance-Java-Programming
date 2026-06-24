package com.ved.SpringCore;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		
		 ClassPathXmlApplicationContext ac = new ClassPathXmlApplicationContext("bean.xml");
		 
		 System.out.println("Raju Account Creation");
		 
		 Account acc = ac.getBean("account",Account.class);
		 acc.setUsername("raju");
		 acc.setAddress("Data");
		 acc.setPassword("123");
		 acc.setFullName("raju k k");
		 
		 System.out.println(acc);
		 
		 
		 System.out.println("Kaju Account Creation");
		 Account acc1 = ac.getBean("account",Account.class);
		 acc1.setUsername("kaju");
		 acc1.setAddress("Data");
		 acc1.setPassword("123");
		 acc1.setFullName("kaju d k");
		 
		 
		 System.out.println(acc1);
	}
}


