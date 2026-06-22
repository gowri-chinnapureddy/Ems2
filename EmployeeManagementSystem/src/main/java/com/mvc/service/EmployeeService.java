package com.mvc.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mvc.model.Employee;
import com.mvc.repository.EmployeeRepository;

@Service

public class EmployeeService {
	private EmployeeRepository repository;

	public EmployeeService(EmployeeRepository repository) {
		super();
		this.repository = repository;
	}

	public Employee saveEmployee(Employee employee) {
		return repository.save(employee);
	}

	public Employee verify(String email, String password) {
		// TODO Auto-generated method stub
		return repository.findByEmailAndPassword(email, password).orElse(new Employee());
	}

	public List<Employee> getAllEmployee() {
		// TODO Auto-generated method stub
		return  repository.findAll();
	}

	public Employee searchUser(int id) {
		// TODO Auto-generated method stub
		return repository.findById(id).orElse(new Employee());
	}

	
	
	

}
