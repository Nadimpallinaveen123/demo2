package com.example.demo;

import java.util.List;

import org.springframework.stereotype.Service;
@Service
public class EmployeeService {
	
	private final EmployeeRepository repository;

	public EmployeeService(EmployeeRepository repository) {
		this.repository = repository;
	}
	
	public List<Employee> getAllEmployees(){
		return repository.findAll();
	}
	
	public Employee getEmployeeById(Integer id ) {
		return repository.findById(id).orElse(null);
		
	}
	public Employee addEmployee(Employee employee) {
		return repository.save(employee);
		
	}
	public Employee updateEmployee(Integer id , Employee updateEmployee) {
		Employee employee = repository.findById(id).orElse(null);
		if(employee!=null) {
			employee.setName(updateEmployee.getName());
			employee.setSalary(updateEmployee.getSalary());
			return repository.save(employee);
		}
		return null;
		
	}
	
	public void deleteEmployee(Integer id) {
		repository.deleteById(id);
		
	}
	

}
