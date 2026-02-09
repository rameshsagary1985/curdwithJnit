package com.example.curdwithJnit.service;

import com.example.curdwithJnit.model.Department;

public interface DepartmentServiceI {
	
    Department getDepartment(Long id);
	
	String addDepartment(Department department);
	
	String updateDepartment(Department department);

}
