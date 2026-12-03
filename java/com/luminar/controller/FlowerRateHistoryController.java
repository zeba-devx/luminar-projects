/**
 * @author zeba
 * @purpose Flower rate history controller
 * @since 2026
 */

package com.luminar.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.luminar.entity.Flower;
import com.luminar.entity.FlowerRateHistory;
import com.luminar.service.FlowerRateHistoryService;
import com.luminar.service.FlowerService;

@Controller
public class FlowerRateHistoryController {

	private final FlowerRateHistoryService flowerRateHistoryService;
	private final FlowerService flowerService;

	// Constructor Injection

	public FlowerRateHistoryController(FlowerRateHistoryService flowerRateHistoryService, FlowerService flowerService) {
		this.flowerRateHistoryService = flowerRateHistoryService;
		this.flowerService = flowerService;
	}

	// =======================================================================================================================================

	@GetMapping("/flower")
	public String flowerPage(Model model) {
		List<FlowerRateHistory> flowerList = flowerRateHistoryService.getAllFlowerDetails();
		model.addAttribute("flowers", flowerList);
		return "flower/flower-page";

	}
	// =======================================================================================================================================

	@GetMapping("/flower-rate")
	public String addFlowerRate(Model model) {
		FlowerRateHistory flowerRate = new FlowerRateHistory();
		flowerRate.setFlower(new Flower());

		model.addAttribute("flowerRate", flowerRate);
		model.addAttribute("flowers", flowerService.getActiveFlowers());

		return "flower/add-flower-rate";
	}
	// =======================================================================================================================================

	@PostMapping("/save-flower-rate")
	public String saveFlowerRates(@ModelAttribute FlowerRateHistory flowerRateHistory) {
		flowerRateHistoryService.saveFlowerRate(flowerRateHistory);
		return "redirect:/flower";
	}
	// =======================================================================================================================================

	@GetMapping("/view-details/{id}")
	public String viewDetails(@PathVariable("id") Long id, Model model) {
		model.addAttribute("flower", flowerService.getFlowerById(id));
		model.addAttribute("flowerRate", flowerRateHistoryService.getFlowerDetailsById(id));
		return "flower/flower-details";
	}

}
