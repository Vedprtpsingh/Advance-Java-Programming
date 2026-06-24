package com.ved.SpringCore;


public class Controller {
	
	
	
	public Controller(Service service) {

		this.service = service;
	}

	private Service service;   // Dependency 
	public void setService(Service service) {
		this.service=service;

	}
	public void doPost() {
		// TODO Auto-generated method stub
		System.out.println("Post Call");
		
		service.test1();

	}
	
	public void doGet() {
		// TODO Auto-generated method stub
		System.out.println("Get Call");
		
		service.test2();

	}
}