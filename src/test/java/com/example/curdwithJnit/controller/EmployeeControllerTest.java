package com.example.curdwithJnit.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.example.curdwithJnit.model.Employee;
import com.example.curdwithJnit.service.EmployeeServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
@WebMvcTest(EmployeeController.class)
//@WebMvcTest is for unit testing the web layer in isolation, loading only web-related components like controllers and filters. 
class EmployeeControllerTest {

	 @Autowired
	    private MockMvc mockMvc;
	 ////MockMvc is a core part of the Spring Test framework used in Spring Boot for testing the web (controller) layer of an application without starting a full HTTP server. It simulates HTTP requests to your controllers and allows for verification of responses, status codes, and other details.

	  
	    //The key difference is that @Mock is a pure Mockito annotation used for isolated unit tests without a Spring context,
	    //while @MockBean is a Spring Boot annotation used in integration tests to replace a real bean within the Spring Application Context. 
	  @MockBean
	 private EmployeeServiceImpl employeeService;

	    @Autowired
	    private ObjectMapper objectMapper;
	    //In a Spring Boot application, the ObjectMapper (from the Jackson library) is automatically configured and used for converting Java objects to JSON (serialization) and JSON to Java objects (deserialization) in web requests and responses. You can inject and customize this default instance or define your own custom mappers. 

	    @BeforeEach
	    public void setup() {
	        MockitoAnnotations.openMocks(this);
	        //openMocks initializes the annotation framework (usually in a @BeforeEach method), while @InjectMocks acts on a specific object instance to inject its dependencies.
	    }

	  

	    @Test
	    public void testGetEmployeeById() throws Exception {
	        Employee e1 = new Employee(1L,"John Doe", "Engineering", 5000);
	        when(employeeService.getEmployee(1L)).thenReturn(e1);
	       // when(employeeService.getEmployee(1L)).thenReturn(Optional.of(e1));

	        mockMvc.perform(MockMvcRequestBuilders.get("/getEmployee/1"))
	                .andExpect(MockMvcResultMatchers.status().isOk())
	                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(1L))
	                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("John Doe"))
	                .andExpect(MockMvcResultMatchers.jsonPath("$.department").value("Engineering"))
	                .andExpect(MockMvcResultMatchers.jsonPath("$.salary").value(5000));
	    }
	    
	    @Test
	    public void testAddEmployee() throws Exception
	    {
	    	// 1. Arrange: Create data and define behavior
	    	 Employee e1 = new Employee(1L,"John Doe", "Engineering", 5000);
	        String successMsg = "Employee added successfully";
	        
	        when(employeeService.addEmployee((Employee) any(Employee.class))).thenReturn(successMsg);

	        // 2. Act & Assert: Perform the post and check results
	        mockMvc.perform(post("/addEmployee")
	                .contentType(MediaType.APPLICATION_JSON)
	                .content(objectMapper.writeValueAsString(e1))) // Convert emp to JSON
	              //  .andExpect(status().isOk())
	        .andExpect(MockMvcResultMatchers.status().isOk())
	        .andExpect(MockMvcResultMatchers.content().string(successMsg));
	               // .andExpect(content().string(successMsg));
	    }
	    
	    @Test
		void testUpdateEmployee() throws Exception {
	    	 Employee e1 = new Employee(1L,"John Doe", "Engineering", 5000);
		        String successMsg = "Employee updated  successfully";
		        when(employeeService.updateEmployee(any(Employee.class))).thenReturn(successMsg);
		        mockMvc.perform(MockMvcRequestBuilders.put("/updateEmployee")
		        		.contentType(MediaType.APPLICATION_JSON)
		        		.content(objectMapper.writeValueAsString(e1)))
		        .andExpect(MockMvcResultMatchers.status().isOk())
		        .andExpect(MockMvcResultMatchers.content().string(successMsg));
		}

	    

	   /* @Test
	    public void testGetAllEmployees() throws Exception {
	        List<Employee> employees = new ArrayList<>();
	        employees.add(new Employee( "John Doe", "Engineering", 5000));
	        employees.add(new Employee( "Jane Doe", "HR", 4500));
	       // when(employeeService.get)
	       when(employeeService.getAllEmployees()).thenReturn(employees);

	        mockMvc.perform(MockMvcRequestBuilders.get("/employees"))
	                .andExpect(MockMvcResultMatchers.status().isOk())
	                .andExpect(MockMvcResultMatchers.jsonPath("$[0].id").value(1))
	                .andExpect(MockMvcResultMatchers.jsonPath("$[0].name").value("John Doe"))
	                .andExpect(MockMvcResultMatchers.jsonPath("$[0].department").value("Engineering"))
	                .andExpect(MockMvcResultMatchers.jsonPath("$[0].salary").value(5000))
	                .andExpect(MockMvcResultMatchers.jsonPath("$[1].id").value(2))
	                .andExpect(MockMvcResultMatchers.jsonPath("$[1].name").value("Jane Doe"))
	                .andExpect(MockMvcResultMatchers.jsonPath("$[1].department").value("HR"))
	                .andExpect(MockMvcResultMatchers.jsonPath("$[1].salary").value(4500));
	    }*/
}
