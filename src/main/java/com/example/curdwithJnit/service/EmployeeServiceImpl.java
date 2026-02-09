package com.example.curdwithJnit.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.curdwithJnit.Exception.ElementAlreadyExists;
import com.example.curdwithJnit.Exception.NosuchElementException;
import com.example.curdwithJnit.model.Employee;
import com.example.curdwithJnit.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeServiceI{

    @Autowired
    private EmployeeRepository employeeRepository;
    
    
    @Override
	public Employee getEmployee(Long id) {
		// TODO Auto-generated method stub
    	return employeeRepository.findById(id).orElseThrow(()-> new NosuchElementException("no employee present with the id ="+id));
	}

	@Override
	public String addEmployee(Employee employee) {


		Optional<Employee> optinalemp=employeeRepository.findById(employee.getId());//.orElseThrow(()-> new NosuchElementException("no customer present with the id ="+id));
		if(!optinalemp.isPresent()) {
			employeeRepository.save(employee);
			return "Employee added successfully";
		}
		else
		{
			throw new ElementAlreadyExists("Employee already exists with this id::"+employee.getId());
		}
	
	
	}

	

	

	@Override
	public String updateEmployee(Employee employee) {
		Optional<Employee> empoptional=employeeRepository.findById(employee.getId());//.orElseThrow(()-> new NosuchElementException("no customer present with the id ="+id));
		if(empoptional.isPresent()) {
		System.out.println("emploee details "+empoptional.get().getDepartment());
		System.out.println("empoptional.isPresent()===="+empoptional.isPresent());
		}
		if(empoptional.isPresent()) {
			empoptional.get().setName(employee.getName());
			empoptional.get().setSalary(employee.getSalary());
			empoptional.get().setDepartment(employee.getDepartment());
			employeeRepository.save(empoptional.get());
			return "updated employee details successfully";
		}
		else
		{
			throw new NosuchElementException("No Such employee exists with empid ::"+employee.getId());
		}
	}

	/*@Override
	public String addEmployee(Long id) {
		return customerrepository.findById(id).orElseThrow(()-> new NosuchElementException("no customer present with the id ="+id));*/
		/*Optional<Employee> empOptional=employeeRepository.findById(employee.getId());
		System.out.println("emploee details==== "+empOptional.get().getDepartment());
		System.out.println("empoptional.isPresent()===="+empOptional.isPresent());
		if(!empOptional.isPresent())
		{
			employeeRepository.save(empOptional.get());
			return "employee details saved successfully"+empOptional.get();
		}
		else
		{
			throw new EmployeeAlreadyExistsException("Employee details exists with the id::::"+employee.getId());
		}
	}*/


   /* public String saveEmployee(Employee employee) {
    Optional<Employee> existingemp=	employeeRepository.findById(employee.getId());
    if(existingemp.isPresent())
    {
    	employeeRepository.save(employee);
   	 return "saved employee successfully";
    	
    }else
    {
    	throw new EmployeeAlreadyExistsException("employee is present already"+employee.getId());
    }
       
    }

    public Employee getEmployeeById(Long id) {
    	return employeeRepository.findById(id).orElseThrow(()-> new NoSuchEmployeeExistsException("no employee present with the id ="+id));
    	
         
    }

    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }*/
}
