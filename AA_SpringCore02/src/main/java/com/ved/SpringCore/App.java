package com.ved.SpringCore;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		
		 ClassPathXmlApplicationContext ac = new ClassPathXmlApplicationContext("bean.xml");
		 Demo d=ac.getBean("demo",Demo.class);
		 d.show();
		 
		 
		 Femo f=ac.getBean("femo",Femo.class);
		 f.show();
	}
}


