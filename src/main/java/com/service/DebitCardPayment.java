package com.service;

public class DebitCardPayment implements IPayment  {

	public void processPayment(double amount)
	{
	  System.out.println("Payment processed via debit card Rs : "+amount);	
	}
	
	
	
	
	
}
