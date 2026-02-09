package com.example.curdwithJnit.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.example.curdwithJnit.model.Employee;
@DataJpaTest
//The annotation @AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE) is used in Spring Boot tests to tell the framework not to replace the application's default data source with an embedded test database. 
//@DataJpaTest is a Spring Boot annotation for testing the repository layer, enabling a focused, transactional, and in-memory database test slice. It disables full auto-configuration, scanning only for @Entity beans and @Repository interfaces, speeding up tests. By default, tests roll back after each method
@AutoConfigureTestDatabase(replace = Replace.NONE)
//@AutoConfigureTestDatabase: This annotation is used to customize that behavior.
//replace = AutoConfigureTestDatabase.Replace.NONE: This specific configuration instructs Spring Boot to use the data source that is already defined in your main application configuration (e.g., in application.properties or application.yml), rather than swapping it out for an embedded one. 
class EmployeeRepositoryTest {

	@Autowired
    private EmployeeRepository employeeRepository;

    @Test
    public void testSaveEmployee() {
        Employee employee = new Employee("John Doe", "Engineering", 60000);
        Employee savedEmployee = employeeRepository.save(employee);
        assertNotNull(savedEmployee);
        assertEquals("John Doe", savedEmployee.getName());
    }

    @Test
    public void testGetEmployee() {
        Employee employee = employeeRepository.save(new Employee("Jane Doe", "Marketing", 70000));
        Employee fetchedEmployee = employeeRepository.findById(employee.getId()).orElse(null);
        assertNotNull(fetchedEmployee);
        assertEquals(employee.getId(), fetchedEmployee.getId());
    }

   /* @Test
    public void testGetListOfEmployees() {
        employeeRepository.save(new Employee("John Doe", "Engineering", 60000));
        employeeRepository.save(new Employee("Jane Doe", "Marketing", 70000));
        List<Employee> employees = employeeRepository.findAll();
        assertNotNull(employees);
        assertEquals(4500, employees.get(1).getSalary());
    }*/

    @Test
    public void testUpdateEmployee() {
        Employee employee = employeeRepository.save(new Employee("John Doe", "Engineering", 60000));
        employee.setName("John Smith");
        employeeRepository.save(employee);
        Employee updatedEmployee = employeeRepository.findById(employee.getId()).orElse(null);
        assertNotNull(updatedEmployee);
        assertEquals("John Smith", updatedEmployee.getName());
    }

  /*  @Test
    public void testDeleteEmployee() {
        Employee employee = employeeRepository.save(new Employee("John Doe", "Engineering", 60000));
        employeeRepository.deleteById(employee.getId());
        Employee deletedEmployee = employeeRepository.findById(employee.getId()).orElse(null);
        assertNull(deletedEmployee);
    }*/
}
