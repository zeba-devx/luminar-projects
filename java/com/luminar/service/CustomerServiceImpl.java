/**
 * @author zeba
 * @purpose CustomerService Implementation 
 * @since 2026
 */
package com.luminar.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.luminar.entity.Customer;
import com.luminar.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {
	
	private final CustomerRepository customerRepository;
	
	public CustomerServiceImpl(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}

	//==================================================================================================
	/**
	 * Retrieves all customer records from the database.
	 *
	 * @return List of Customer objects containing all customer details.
	 */

	@Override
	public List<Customer> getAllCustomers() {
		return customerRepository.findAll();
	}
	
	//==================================================================================================

	/**
	 * Saves a new customer record in the database.
	 *
	 * @param customer Customer object containing the customer details to be saved.
	 */

	@Override
	public void saveCustomerDetails(Customer customer) {
		customerRepository.save(customer);
		
	}
	//==================================================================================================

	/**
	 * Retrieves customer details using the customer ID.
	 *
	 * @param custId unique ID of the customer.
	 * @return Customer object matching the given customer ID.
	 */
	

	@Override
	public Customer getCustomerById(Long custId) {
		return customerRepository.findById(custId).orElseThrow(()->new RuntimeException("Customer not found"));
	}
	//==================================================================================================

	/**
	 * Updates the details of an existing customer.
	 *
	 * @param customer Customer object containing the updated name, address and phone number.
	 */
	
	@Override
	public void updateCustomerDetails(Customer customer) {
		Customer existingCustomer=customerRepository.findById(customer.getCustId()).orElseThrow(()->new RuntimeException("Customer not found"));
		
		existingCustomer.setCustName(customer.getCustName());
		existingCustomer.setCustAddress(customer.getCustAddress());
		existingCustomer.setCustPhone(customer.getCustPhone());
		
		customerRepository.save(existingCustomer);
		
	}
	//==================================================================================================

	/**
	 * Deletes a customer record using the customer ID.
	 *
	 * @param custId unique ID of the customer to be deleted.
	 */

	@Override
	public void deleteCustomerById(Long custId) {
		customerRepository.deleteById(custId);
	}

}
