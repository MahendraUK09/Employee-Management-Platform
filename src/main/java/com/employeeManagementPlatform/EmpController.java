package com.employeeManagementPlatform;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/emp")
public class EmpController {

	@Autowired
	EmpRepository empRepository;

	@PostMapping("/add")
	String addEmployee(@RequestBody Employee emp) {

		empRepository.save(emp);

		return "Employee added successfully";
	}

	@GetMapping("/{id}")
	Optional<Employee> getEmployee(@PathVariable long id) {

		return empRepository.findById(id);
	}

	@GetMapping("/All")
	List<Employee> getAllEmployees() {

		return empRepository.findAll();
	}
}
