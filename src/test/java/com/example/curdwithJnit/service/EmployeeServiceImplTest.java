package com.example.curdwithJnit.service;

import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.curdwithJnit.Exception.ElementAlreadyExists;
import com.example.curdwithJnit.Exception.NosuchElementException;
import com.example.curdwithJnit.model.Employee;
import com.example.curdwithJnit.repository.EmployeeRepository;
@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

	@InjectMocks
    private EmployeeServiceImpl employeeService;

    @Mock
    private EmployeeRepository employeeRepository;

   /* @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);
    }*/

    
    @Test
    void testGetEmployee_Success() {
        Employee e1 = new Employee(1L, "John Doe", "IT", 5000);
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(e1));

        Employee result = employeeService.getEmployee(1L);

        assertNotNull(result);
        assertEquals("John Doe", result.getName());
    }
    
    @Test
    void testGetEmployee_NotFound() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.empty());

        // Note: Change 'NosuchElementException' to match your actual class spelling
        assertThrows(NosuchElementException.class, () -> {
            employeeService.getEmployee(1L);
        });
    }

    // --- Tests for addEmployee(employee) ---

    @Test
    void testAddEmployee_Success() {
        Employee e1 = new Employee(1L, "John Doe", "IT", 5000);
        
        // Scenario: ID does not exist in DB
        when(employeeRepository.findById(1L)).thenReturn(Optional.empty());
        //when(employeeRepository.save((Employee) anything()));
        when(employeeRepository.save(any(Employee.class))).thenReturn(e1);
        String response = employeeService.addEmployee(e1);

        assertEquals("Employee added successfully", response);
        verify(employeeRepository, times(1)).save(e1);
    }

    @Test
    void testAddEmployee_AlreadyExists() {
        Employee e1 = new Employee(1L, "John Doe", "IT", 5000);
        
        // Scenario: ID already exists in DB
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(e1));

        // Note: Change 'ElementAlreadyExists' to match your custom Exception class
        assertThrows(ElementAlreadyExists.class, () -> {
            employeeService.addEmployee(e1);
        });

        // Verify save was NEVER called because it already exists
        verify(employeeRepository, never()).save((Employee) any(Employee.class));
    }
    
    @Test
    void testupdateEmployee_Success()
    {
    	//given
    	  Employee e1 = new Employee(1L, "John Doe", "IT", 5000);
    	  Employee dummyemp = new Employee(1L, "Ramesh", "Sagar", 9000);
    	  Optional<Employee> empoptional = null;
    	  empoptional= empoptional.of(e1);
    	  empoptional.get().setName(dummyemp.getName());
    	  empoptional.get().setSalary(dummyemp.getSalary());
    	  empoptional.get().setDepartment(dummyemp.getDepartment());
    	 // String successmsg="updated successfully";
    	//when
    	  when(employeeRepository.findById(1L)).thenReturn(Optional.of(e1));
    	  when(employeeRepository.save(any(Employee.class))).thenReturn(e1);
    	//  when(employeeRepository.save(empoptional.get()));    
    	  String response = employeeService.updateEmployee(e1);
    	//then
    	 
    	  assertEquals("updated employee details successfully", response);
    	  verify(employeeRepository, times(1)).save(e1);
    	
    }
    
    @Test
    void testupdateEmployee_NoSuchElement()
    {
    	//given
    	  Employee e1 = new Employee(1L, "John Doe", "IT", 5000);
    	  Employee dummyemp = new Employee(2L, "Ramesh", "Sagar", 9000);
    	 /* Optional<Employee> empoptional = null;
    	  empoptional= empoptional.of(e1);
    	empoptional.get().setName(dummyemp.getName());
    	  empoptional.get().setSalary(dummyemp.getSalary());
    	  empoptional.get().setDepartment(dummyemp.getDepartment());*/
    	 // String successmsg="updated successfully";
    	//when
    	  when(employeeRepository.findById(2L)).thenReturn(Optional.ofNullable(null));
    	 // when(employeeRepository.save(any(Employee.class))).thenReturn(dummyemp);
    	//  when(employeeRepository.save(empoptional.get()));   
    	  
    	  // Note: Change 'NosuchElementException' to match your custom Exception class
          assertThrows(NosuchElementException.class, () -> {
              employeeService.updateEmployee(dummyemp);
          });
    	 // String response = employeeService.updateEmployee(dummyemp);
    	//then
    	 
    	 // assertEquals("updated employee details successfully", response);
    	  verify(employeeRepository, never()).save((Employee) any(Employee.class));
    	
    }
  
}
