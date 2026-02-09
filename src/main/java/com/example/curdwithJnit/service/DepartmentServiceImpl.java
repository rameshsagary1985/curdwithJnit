package com.example.curdwithJnit.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.curdwithJnit.Exception.ElementAlreadyExists;
import com.example.curdwithJnit.Exception.NosuchElementException;
import com.example.curdwithJnit.model.Department;
import com.example.curdwithJnit.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentServiceI {

    @Autowired
    private DepartmentRepository departmentRepository;
    
   /* public Optional<Department> getDepartmentById(Long id) {
        return departmentRepository.findById(id);
    }

    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }

   

    public void deleteDepartment(Long id) {
    	departmentRepository.deleteById(id);
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }
*/
	@Override
	public Department getDepartment(Long id) {
		Optional<Department> existingDept=departmentRepository.findById(id);
		if(existingDept.isPresent())
		{
			return existingDept.get();
		}
		
		 throw new NosuchElementException("no departmetn found with the Dept ID"+id);
		 
	}

	@Override
	public String addDepartment(Department department) {
		Optional<Department> existingDept=departmentRepository.findById(department.getId());
		if(!existingDept.isPresent())
		{
			departmentRepository.save(department);
			return "department added successfully";
		}
		else
		{
			throw new ElementAlreadyExists("department already exists with this id::"+department.getId());
		}
	}

	@Override
	public String updateDepartment(Department department) {
		Optional<Department> existingDept=departmentRepository.findById(department.getId());
		if(existingDept.isPresent())
		{
			existingDept.get().setName(department.getName());
			departmentRepository.save(existingDept.get());
			return "department details added successfully";
		}
		else
		{
			throw new NosuchElementException("No Such department exists with deptid ::"+department.getId());
		}
		
	}
}
