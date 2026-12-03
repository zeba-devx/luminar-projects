/**
 * @author zeba
 * @purpose Report controller
 * @since 2026
 */
package com.luminar.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.luminar.entity.FlowerRateHistory;
import com.luminar.entity.Payment;
import com.luminar.entity.SalesMainDetail;
import com.luminar.entity.StockDetail;
import com.luminar.service.ReportService;

@Controller
public class ReportController {

	private final ReportService reportService;

	// Constructor Injection
	
	public ReportController(ReportService reportService) {
		this.reportService = reportService;
	}
	
	// =======================================================================================================================================
	
	@GetMapping("/reports")
	public String reportPage() {
		return "reports/report-page";
	}
	
	// =======================================================================================================================================

	@GetMapping("/sales-report")
	public String salesReport(Model model) {

		return "reports/sales-report";
	}
	
	// =======================================================================================================================================

	@PostMapping("/generate-sales-report")
	public String generateSalesReport(@RequestParam LocalDate fromDate, @RequestParam LocalDate toDate, Model model) {

		List<SalesMainDetail> sales = reportService.getSalesReport(fromDate, toDate);

		model.addAttribute("sales", sales);
		model.addAttribute("fromDate", fromDate);
		model.addAttribute("toDate", toDate);
		model.addAttribute("totalSales", reportService.getTotalSales(sales));
		return "reports/sales-report";
	}
	
	// =======================================================================================================================================

	@GetMapping("/payment-report")
	public String generatePaymentReport(Model model) {

		List<Payment> payments = reportService.getPaymentReport();

		model.addAttribute("payments", payments);

		model.addAttribute("totalPayments", payments.size());

		model.addAttribute("totalAmount", reportService.getTotalPaymentAmount(payments));

		return "reports/payment-report";
	}

	// =======================================================================================================================================

	@GetMapping("/stock-report")
	public String stockReport(Model model) {

		List<StockDetail> stocks = reportService.getStockReport();

		model.addAttribute("stocks", stocks);

		Double totalStock = 0.0;

		for (StockDetail stock : stocks) {
			totalStock += stock.getStockQty();
		}

		model.addAttribute("totalStock", totalStock);
		model.addAttribute("totalFlowers", stocks.size());

		return "reports/stock-report";
	}
	
	// =======================================================================================================================================

	@GetMapping("/flower-rate-report")
	public String flowerRateReport(Model model) {

		List<FlowerRateHistory> rates = reportService.getFlowerRateReport();

		model.addAttribute("rates", rates);

		return "reports/flower-report";
	}

}
