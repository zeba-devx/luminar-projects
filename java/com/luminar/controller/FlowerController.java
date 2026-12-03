/**
 * @author : zeba
 * @since  : 2026
 * @purpose: flower controller page
 */

package com.luminar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.luminar.entity.Flower;
import com.luminar.service.FlowerService;


@Controller
public class FlowerController {
	
	private final FlowerService flowerService;
	
	// constructor injection
	
	public FlowerController(FlowerService flowerService) {
		this.flowerService = flowerService;
	}
	//=======================================================================================================================================
	
	@GetMapping("/flower-details")
	public String flowerDetails(Model model) {
		model.addAttribute("flowers", flowerService.getAllFlowers());
		return "flower/flower-details-page";
	}

	//=======================================================================================================================================

	@GetMapping("/add-flower")
	public String addFlower(Model model) {
		model.addAttribute("flower", new Flower());
		return "flower/add-flower-form";
		
	}
	
	//=======================================================================================================================================

	@PostMapping("/save-flower")
	public String saveFlower(@ModelAttribute Flower flower) {
		flowerService.saveFlowerDetails(flower);
		return "redirect:/flower-details";
	}

	//=======================================================================================================================================

	@GetMapping("/edit-flower/{id}")
	public String editFlower(@PathVariable("id") Long id,Model model) {
		model.addAttribute("flower", flowerService.getFlowerById(id));
		return "flower/edit-flower-form";
	}
	
	//=======================================================================================================================================

	@PostMapping("/update-flower")
	public String updateFlower(@ModelAttribute Flower flower) {
		flowerService.updateFlowerDetails(flower);
		 return "redirect:/flower-details";
	}
	//=======================================================================================================================================

	@GetMapping("/delete-flower/{id}")
	public String deleteFlower(@PathVariable("id") Long id) {
		flowerService.deleteFlowerById(id);
		 return "redirect:/flower-details";
	}
	//=======================================================================================================================================

	@GetMapping("/activate-flower/{id}")
	public String activeteFlower(@PathVariable Long id) {
		flowerService.activateFlowerById(id);
		return "redirect:/flower-details";
	}
}
