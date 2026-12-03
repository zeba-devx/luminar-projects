package com.luminar.service;

import java.util.List;

import com.luminar.entity.Payment;

public interface PaymentService {

	public List<Payment> getAllPayments();
	
	public  void savePayment(Payment payment);
}
