package com.example.curdwithJnit.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.example.curdwithJnit.model.Customer;
import com.example.curdwithJnit.model.Employee;
import com.example.curdwithJnit.service.CustomerServiceImpl;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
@WebMvcTest(CustomerController.class)
//@ExtendWith(MockitoExtension.class)
class CustomerControllerTest {

	
	@Autowired
    private MockMvc mockMvc;
	
	
	@MockBean
	private CustomerServiceImpl customerServiceImpl;
	
	  @Autowired
	    private ObjectMapper objectMapper;
	  
	  @BeforeEach
	    public void setup() {
	        MockitoAnnotations.openMocks(this);
	        //openMocks initializes the annotation framework (usually in a @BeforeEach method), while @InjectMocks acts on a specific object instance to inject its dependencies.
	    }
	
	@Test
	void testGetCustomer() throws Exception {
		Customer custo = new Customer(1L,"raemsh","hyd","ram@gmail.com");
        when(customerServiceImpl.getCustomer(1L)).thenReturn(custo);
       // when(employeeService.getEmployee(1L)).thenReturn(Optional.of(e1));

        mockMvc.perform(MockMvcRequestBuilders.get("/getCustomer/1"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(1L))
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("raemsh"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.address").value("hyd"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.email").value("ram@gmail.com"));
	}

	@Test
	void testAddCustomer() throws Exception {
		Customer custo = new Customer(1L,"raemsh","hyd","ram@gmail.com");
	        String successMsg = "Customer added successfully";
	        
	        when(customerServiceImpl.addCustomer((Customer) any(Customer.class))).thenReturn(successMsg);

	        // 2. Act & Assert: Perform the post and check results
	        mockMvc.perform(post("/addCustomer")
	                .contentType(MediaType.APPLICATION_JSON)
	                .content(objectMapper.writeValueAsString(custo))) // Convert emp to JSON
	              //  .andExpect(status().isOk())
	        .andExpect(MockMvcResultMatchers.status().isOk())
	        .andExpect(MockMvcResultMatchers.content().string(successMsg));
	               // .andExpect(content().string(successMsg));
	}

	@Test
	void testUpdateCustomer() throws Exception {

		Customer custo = new Customer(1L,"raemsh","hyd","ram@gmail.com");
	        String successMsg = "updated customer details successfully";
	        when(customerServiceImpl.updateCustomer(any(Customer.class))).thenReturn(successMsg);
	        mockMvc.perform(MockMvcRequestBuilders.put("/updateCustomer")
	        		.contentType(MediaType.APPLICATION_JSON)
	        		.content(objectMapper.writeValueAsString(custo)))
	        .andExpect(MockMvcResultMatchers.status().isOk())
	        .andExpect(MockMvcResultMatchers.content().string(successMsg));
	
	}

}
