package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EmployeeController {
	
	private final EmployeeService service;

	public EmployeeController(EmployeeService service) {
		this.service = service;
	}
	@GetMapping("/employees")
	public String getEmployees(Model mode) {
		mode.addAttribute("employees",service.getAllEmployees());
		return "employees";
		
	}
	
	@GetMapping("/employees/add")
	public String showAddForm(Model model) {
		model.addAttribute("employee", new Employee());
		return "add-employee";
		
	}
	
	@PostMapping("/employees/save")
	public String saveEmployee(@ModelAttribute Employee employee) {
		service.addEmployee(employee);
		return "redirect:/employees";
	}
	@GetMapping("/employees/delete/{id}")
	public String deleteEmployee(@PathVariable Integer id) {
		service.deleteEmployee(id);
		return "redirect:/employees";
		
	}
	
	
	

}
