package com.bansal.repo;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import com.bansal.entity.Employee;

public interface EmployeeRepository extends Repository<Employee, Integer> {

	@Query("FROM Employee")
	public List<Employee> getAll();
	
	@Query("FROM Employee e WHERE e.id = :id")
	public Employee getById(int id);
}
