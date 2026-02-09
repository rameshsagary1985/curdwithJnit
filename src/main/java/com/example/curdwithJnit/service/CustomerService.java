package com.example.curdwithJnit.service;

import com.example.curdwithJnit.model.Customer;

public interface CustomerService {
	
	Customer getCustomer(Long id);
	
	String addCustomer(Customer customer);
	
	String updateCustomer(Customer customer);

}
