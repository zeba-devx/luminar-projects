package com.luminar.service;

import java.util.List;

import com.luminar.entity.Customer;

public interface CustomerService {
	
	public List<Customer> getAllCustomers();
	
	public void saveCustomerDetails(Customer customer);
	
	public Customer getCustomerById(Long custId);
	
	public void updateCustomerDetails(Customer customer);
	
	public void deleteCustomerById(Long custId);

}
