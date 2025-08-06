package com.service;

public class PaymentService  {

	IPayment payment;//null
	
	
	
	public PaymentService(IPayment payment) {
		this.payment=payment;
		// TODO Auto-generated constructor stub
	}
	
	public void setPay(IPayment payment)
	{
		this.payment=payment;
	}
	
	public void doPayment(double amount)
	{
		payment.processPayment(amount);
		
		
		System.out.println("Payment completed.");
	}
}
