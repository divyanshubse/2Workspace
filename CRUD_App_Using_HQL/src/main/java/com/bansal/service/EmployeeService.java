package com.bansal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bansal.entity.Employee;
import com.bansal.repo.EmployeeRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public Employee getEmployeeById(int id) {
		return employeeRepository.getById(id);
	}

	public void getALLEmployee() {
		List<Employee> allEmployees = employeeRepository.getAll();
		allEmployees.forEach(System.out::println);
	}
	
	@Transactional
	public void save(Employee e) {
		entityManager.persist(e);
	}
	
	@Transactional
	public void update(Employee e) {
		entityManager.merge(e);
	}
	
	@Transactional
	public void delete(int id) {
		Employee byId = employeeRepository.getById(id);
		if(byId != null) {
			entityManager.remove(byId);
		}
	}
}
