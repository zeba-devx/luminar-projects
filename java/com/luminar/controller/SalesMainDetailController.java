/**
 * @author zeba
 * @purpose Sale Main controller
 * @since 2026
 */
package com.luminar.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.luminar.entity.SalesMainDetail;
import com.luminar.service.CustomerService;
import com.luminar.service.FlowerRateHistoryService;
import com.luminar.service.PaymentService;
import com.luminar.service.SalesMainDetailService;
import com.luminar.service.StockDetailsService;

@Controller
public class SalesMainDetailController {
	private final SalesMainDetailService salesMainDetailService;
	private final CustomerService customerService;
	private final FlowerRateHistoryService flowerRateHistoryService;
	private final PaymentService paymentService;
	private final StockDetailsService stockDetailsService;

	// Constructor Injection

	SalesMainDetailController(SalesMainDetailService salesMainDetailService, CustomerService customerService,
			FlowerRateHistoryService flowerRateHistoryService, PaymentService paymentService,
			StockDetailsService stockDetailsService) {
		this.salesMainDetailService = salesMainDetailService;
		this.customerService = customerService;
		this.flowerRateHistoryService = flowerRateHistoryService;
		this.paymentService = paymentService;
		this.stockDetailsService = stockDetailsService;
	}

	// =======================================================================================================================================

	@GetMapping("/sales")
	public String salesPage(Model model) {
		model.addAttribute("salesList", salesMainDetailService.getAllSalesDetails());
		model.addAttribute("payments", paymentService.getAllPayments());
		return "sales/sales-page";
	}

	// =======================================================================================================================================

	@GetMapping("/add-bill")
	public String addBill(Model model) {
		SalesMainDetail sales = new SalesMainDetail();
		sales.setSalesDate(LocalDate.now());

		model.addAttribute("sales", sales);
		model.addAttribute("customers", customerService.getAllCustomers());
		model.addAttribute("flowerRates", flowerRateHistoryService.getLatestFlowerRates(sales.getSalesDate()));
		model.addAttribute("stocks", stockDetailsService.getAllStockDetails());
		return "sales/add-bill-form";
	}
	// =======================================================================================================================================

	@PostMapping("/save-bill")
	public String saveBill(@RequestParam Long customerId,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate salesDate,
			@RequestParam(required = false) List<Long> flowerId,
			@RequestParam(required = false) List<Double> quantity) {

		salesMainDetailService.saveBill(customerId, salesDate, flowerId, quantity);
		return "redirect:/sales";
	}

	@GetMapping("/delete-bill/{id}")
	public String deleteBill(@PathVariable Long id) {
		salesMainDetailService.deleteBill(id);
		return "redirect:/sales";
	}

}
