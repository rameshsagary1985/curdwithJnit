package com.example.curdwithJnit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.curdwithJnit.model.Customer;
import com.example.curdwithJnit.service.CustomerService;

@RestController
//@RequestMapping("/customer/v1")
public class CustomerController {
	
	@Autowired
	private CustomerService customerservice;
	

	    @GetMapping("/getCustomer/{id}")
	    public Customer getCustomer(@PathVariable Long id) {
	        return customerservice.getCustomer(id);
	    }
	    
	    @PostMapping("/addCustomer")
	    public String addCustomer(@RequestBody Customer customer) {
	    	System.out.println("this is from add customer method");
	        return customerservice.addCustomer(customer);
	    }
	    
	    
	    @PutMapping("/updateCustomer")
	    public String updateCustomer(@RequestBody Customer customer) {
	        return customerservice.updateCustomer(customer);
	    }

//	    @GetMapping
//	    public List<Employee> getAllEmployees() {
//	        return employeeService.getAllEmployees();
//	    }
/*@ExceptionHandler(value=NosuchElementException.class)
@ResponseStatus(HttpStatus.NOT_FOUND)
	   public ErrorResponse handleNosuchElementException(NosuchElementException ex)
	   {
		return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
		   
	   }*/

/*@ExceptionHandler(value=CustomerAlreadyExistsException.class)
@ResponseStatus(HttpStatus.CONFLICT)
	   public ErrorResponse handleCustomerAlreadyExistsException(CustomerAlreadyExistsException ex)
	   {
		return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
		   
	   }
*/
}
