package com.service;

public interface IPayment {

	void processPayment(double amount);
	
	default void getIteraste()
	{
		System.out.println("default");
		
	}
}
