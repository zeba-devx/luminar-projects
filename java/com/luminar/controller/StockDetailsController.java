/**
 * @author zeba
 * @purpose Stock Details controller
 * @since 2026
 */
package com.luminar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.luminar.entity.StockDetail;
import com.luminar.service.StockDetailsService;

@Controller
public class StockDetailsController {
	
	private final StockDetailsService stockDetailsService;

	// Constructor Injection
	
	public StockDetailsController(StockDetailsService stockDetailsService) {
		this.stockDetailsService = stockDetailsService;
	}
	
	// =======================================================================================================================================

	@GetMapping("/stock")
	public String stockPage(Model model) {
		model.addAttribute("stocks", stockDetailsService.getAllStockDetails());
		return "stock/stock-details";
	}
	
	// =======================================================================================================================================

	@GetMapping("/edit-stock/{id}")
	public String editStock(@PathVariable Long id,Model model) {
		model.addAttribute("stock", stockDetailsService.getStockById(id));
		return "stock/edit-stock-form";
	}
	
	// =======================================================================================================================================

	@PostMapping("/update-stock")
	public String updateStock(@ModelAttribute StockDetail stock) {
		stockDetailsService.updateStockDetails(stock);
		return "redirect:/stock";
	}
}
