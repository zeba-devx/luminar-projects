/**
 * @author zeba
 * @purpose Customer controller
 * @since 2026
 */
package com.luminar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.luminar.entity.Customer;
import com.luminar.service.CustomerService;

@Controller
public class CustomerController {

	private final CustomerService customerService;
	
	//constructor injection
	
	public CustomerController(CustomerService customerService) {
		this.customerService = customerService;
	}
	
	//===============================================================================================================
	
	@GetMapping("/customers")
	public String customerPage(Model model) {
		model.addAttribute("customers", customerService.getAllCustomers());
		return "customer/customer-page";
	}
	//===============================================================================================================
	
	@GetMapping("/add-customer")
	public String addCustomer(Model model) {
		model.addAttribute("customer", new Customer());
		return "customer/add-customer-form";
	}
	//===============================================================================================================
	
	@PostMapping("/save-customer")
	public String saveCustomer(@ModelAttribute Customer customer) {
		customerService.saveCustomerDetails(customer);
		return "redirect:/customers";
	}
	
	//===============================================================================================================

	@GetMapping("/edit-customer/{id}")
	public String editCustomer(@PathVariable Long id,Model model) {
		model.addAttribute("customer", customerService.getCustomerById(id));
		return "customer/edit-customer-form";
		
	}
	//===============================================================================================================
	
	@PostMapping("/update-customer")
	public String updateCustomer(@ModelAttribute Customer customer) {
		customerService.updateCustomerDetails(customer);
		return "redirect:/customers";
		
	}
	//===============================================================================================================

	@GetMapping("/delete-customer/{id}")
	public String deleteCustomer(@PathVariable Long id) {
		customerService.deleteCustomerById(id);
		return "redirect:/customers";
	}
	
}
