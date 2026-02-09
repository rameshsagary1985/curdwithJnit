package com.example.curdwithJnit.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.curdwithJnit.Exception.ElementAlreadyExists;
import com.example.curdwithJnit.Exception.NosuchElementException;
import com.example.curdwithJnit.model.Customer;
import com.example.curdwithJnit.repository.CustomerRepository;
@Service
public class CustomerServiceImpl implements CustomerService{
	
	@Autowired
	private CustomerRepository customerrepository;

	@Override
	public Customer getCustomer(Long id) {
		return customerrepository.findById(id).orElseThrow(()-> new NosuchElementException("no customer present with the id ="+id));
	}

	@Override
	public String addCustomer(Customer customer) {
		Optional<Customer> custoptional=customerrepository.findById(customer.getId());//.orElseThrow(()-> new NosuchElementException("no customer present with the id ="+id));
		if(!custoptional.isPresent()) {
			customerrepository.save(customer);
			return "Customer added successfully";
		}
		else
		{
			throw new ElementAlreadyExists("Customer already exists with this id::"+customer.getId());
		}
	}

	@Override
	public String updateCustomer(Customer customer) {
		Optional<Customer> custoptional=customerrepository.findById(customer.getId());//.orElseThrow(()-> new NosuchElementException("no customer present with the id ="+id));
		if(custoptional.isPresent()) {
			custoptional.get().setName(customer.getName());
			custoptional.get().setAddress(customer.getAddress());
			custoptional.get().setEmail(customer.getEmail());
			customerrepository.save(custoptional.get());
			return "updated customer details successfully";
		}
		else
		{
			throw new NosuchElementException("No Such Customer exists with custid ::"+customer.getId());
		}
	}

}
