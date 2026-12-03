/**
 * @author zeba
 * @purpose PaymentService Implementation 
 * @since 2026
 */
package com.luminar.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.luminar.entity.Payment;
import com.luminar.entity.SalesMainDetail;
import com.luminar.repository.PaymentRepository;
import com.luminar.repository.SalesMainDetailRepository;

@Service
public class PaymentServiceImpl implements PaymentService {

	private final PaymentRepository paymentRepository;
	private final SalesMainDetailRepository mainDetailRepository;

	// Constructor injection

	public PaymentServiceImpl(PaymentRepository paymentRepository, SalesMainDetailRepository mainDetailRepository) {
		this.paymentRepository = paymentRepository;
		this.mainDetailRepository = mainDetailRepository;
	}

//============================================================================================================================================
	/**
	 * Retrieves all payment records from the database.
	 *
	 * @return list of all payment records
	 */

	@Override
	public List<Payment> getAllPayments() {
		return paymentRepository.findAll();
	}

//================================================================================================================================================
	/**
	 * Saves payment details for an existing sales bill. Checks whether the bill has
	 * already been paid before saving. Sets the payment date to the current date.
	 *
	 * @param payment Payment object containing the payment details and associated
	 *                sales ID
	 * @throws RuntimeException if the bill is already paid
	 * @throws RuntimeException if the sales details are not found
	 */

	@Override
	public void savePayment(Payment payment) {

		Long salesId = payment.getSales().getSalesId();

		// Check whether this bill is already paid
		Payment existingPayment = paymentRepository.findBySalesSalesId(salesId);

		if (existingPayment != null) {
			throw new RuntimeException("This bill is already paid");
		}

		// Fetch existing sales details
		SalesMainDetail sales = mainDetailRepository.findById(salesId)
				.orElseThrow(() -> new RuntimeException("Sales details not found"));

		payment.setSales(sales);
		payment.setPaymentDate(LocalDate.now());

		paymentRepository.save(payment);
	}

}
