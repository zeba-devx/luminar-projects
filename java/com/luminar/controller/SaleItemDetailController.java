/**
 * @author zeba
 * @purpose Sale Item controller
 * @since 2026
 */
package com.luminar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.luminar.entity.SaleItemDetail;
import com.luminar.service.PaymentService;
import com.luminar.service.SaleItemDetailService;

@Controller
public class SaleItemDetailController {

	private final SaleItemDetailService detailService;
	private final PaymentService paymentService;

	
	// Constructor Injection

	SaleItemDetailController(SaleItemDetailService detailService, PaymentService paymentService) {
		this.detailService = detailService;
		this.paymentService = paymentService;
	}
	

	// =======================================================================================================================================

	@GetMapping("/view-sale-details/{id}")
	public String viewSaleDetails(@PathVariable Long id, Model model) {
		model.addAttribute("sales", detailService.getAllSalesById(id));
		model.addAttribute("payments", paymentService.getAllPayments());
		return "sales/view-sales-page";
	}
	// =======================================================================================================================================

	@GetMapping("/edit-sale-item/{id}")
	public String editSaleItem(@PathVariable Long id, Model model) {
		model.addAttribute("saleItem", detailService.getSaleIemDetailsById(id));
		return "/sales/edit-sale-item-form";
	}
	// =======================================================================================================================================

	@PostMapping("/update-sale-item")
	public String updateSaleItem(@ModelAttribute SaleItemDetail detail) {

		Long salesId = detailService.getSaleItemById(detail.getSalesItemId()).getSales().getSalesId();

		detailService.updateSaleItemDetails(detail);

		return "redirect:/view-sale-details/" + salesId;
	}

	// =======================================================================================================================================

	@GetMapping("/delete-sale-item/{id}")
	public String deleteSaleItem(@PathVariable Long id) {
		SaleItemDetail itemDetail = detailService.getSaleIemDetailsById(id);
		detailService.deleteSaleItem(id);
		return "redirect:/view-sale-details/" + itemDetail.getSales().getSalesId();
	}

}
