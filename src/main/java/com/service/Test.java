package com.service;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		
		//starting to IOC
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
	
	
		PaymentService service = context.getBean(PaymentService.class);
	
		service.doPayment(2000);
	}
}
