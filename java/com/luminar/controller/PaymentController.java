/**
 * @author zeba
 * @purpose Flower Payment controller
 * @since 2026
 */
package com.luminar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.luminar.entity.Payment;
import com.luminar.service.PaymentService;
import com.luminar.service.SalesMainDetailService;

@Controller
public class PaymentController {
	
	private final PaymentService paymentService;
	private final SalesMainDetailService mainDetailService;

	// Constructor Injection

	public PaymentController(PaymentService paymentService, SalesMainDetailService mainDetailService) {
		this.paymentService = paymentService;
		this.mainDetailService = mainDetailService;
	}

	// =======================================================================================================================================

	@GetMapping("/payments")
	public String paymentPage(Model model) {
		model.addAttribute("payments", paymentService.getAllPayments());
		model.addAttribute("sales", mainDetailService.getAllSalesDetails());
		return "payment/payment-page";
	}
	// =======================================================================================================================================
	
	@GetMapping("/make-payment/{id}")
	public String makePayment(@PathVariable Long id,Model model) {
		model.addAttribute("payment", new Payment());
		model.addAttribute("sale", mainDetailService.getSalesById(id));
		return "payment/payment-form";	
	}
	
	// =======================================================================================================================================

	@PostMapping("/save-payment")
	public String savePayment(@ModelAttribute Payment payment) {
	    paymentService.savePayment(payment);
	    return "redirect:/payments";
	}
	

}
