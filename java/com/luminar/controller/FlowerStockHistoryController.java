/**
 * @author zeba
 * @purpose Flower Stock history controller
 * @since 2026
 */
package com.luminar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.luminar.entity.FlowerStockHistory;
import com.luminar.service.FlowerService;
import com.luminar.service.FlowerStockHistoryService;

@Controller
public class FlowerStockHistoryController {
	
	private final FlowerStockHistoryService flowerStockHistoryService;
	private final FlowerService flowerService ;

	// Constructor Injection
	
	public FlowerStockHistoryController(FlowerStockHistoryService flowerStockHistoryService,FlowerService flowerService) {
		this.flowerStockHistoryService = flowerStockHistoryService;
		this.flowerService = flowerService;
	}
	
	// =======================================================================================================================================
	
	@GetMapping("/add-stock")
	public String addStock(Model model) {
		model.addAttribute("flowers", flowerService.getActiveFlowers());
		model.addAttribute("stockHistory",new FlowerStockHistory());
		return "stock/add-stock-form";
	}
	
	// =======================================================================================================================================
	
	@PostMapping("/save-stock")
	public String saveStock(@ModelAttribute FlowerStockHistory stockHistory) {
		flowerStockHistoryService.saveStockDetails(stockHistory);
		return "redirect:/stock";
	}
	
	// =======================================================================================================================================

	@GetMapping("/view-history/{id}")
	public String viewHistory(@PathVariable Long id,Model model) {
		model.addAttribute("stockHistory", flowerStockHistoryService.getStockHistoryById(id));
		return "stock/display-stock-history";
	}
}
