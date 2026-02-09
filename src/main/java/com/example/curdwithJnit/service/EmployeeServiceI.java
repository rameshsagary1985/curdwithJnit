package com.example.curdwithJnit.service;

import com.example.curdwithJnit.model.Employee;

public interface EmployeeServiceI {

	Employee getEmployee(Long id);
	
	String addEmployee(Employee employee);
	
	String updateEmployee(Employee employee);
}
