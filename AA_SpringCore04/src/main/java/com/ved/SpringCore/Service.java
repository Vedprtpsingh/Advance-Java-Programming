package com.ved.SpringCore;

public class Service {
	public Service(Dao dao) {// use in xml = constructor-arg
		this.dao = dao;
	}
	
	
	private Dao dao;
	
	
	public void setDao(Dao dao) {
		this.dao=dao;
	}
	public void test1() {
		// TODO Auto-generated method stub
		System.out.println("Service 1 Call");
		dao.test1();	
	}
	public void test2() {
		// TODO Auto-generated method stub
		System.out.println("Service 2 Call");
		dao.test2();
	}

}
