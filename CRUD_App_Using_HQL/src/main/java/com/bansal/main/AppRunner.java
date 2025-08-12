package com.bansal.main;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.bansal.entity.Employee;
import com.bansal.service.EmployeeService;

@Component
public class AppRunner implements CommandLineRunner {

	@Autowired
	private EmployeeService employeeService;
	
	@Override
	public void run(String... args) throws Exception {
		Scanner sc=new Scanner(System.in);
		
		while(true) {
			System.out.println("!!----------------Menu---------------!!");
			System.out.println("1. Add employee into DB");
			System.out.println("2. Get Employee from DB By ID");
			System.out.println("3. Get All Employee from DB");
			System.out.println("4. Update existing employee in DB");
			System.out.println("5. Delete Employee from DB");
			System.out.println("6. Exit");
			System.out.println("---------------------------------------");
			System.out.print("Enter your choice=");
			int choice=sc.nextInt();
			
			switch (choice) {
			case 1 -> {
				Employee e = new Employee();
				System.out.println("Enter Employee name:");
				e.setEname(sc.next());
				System.out.println("Enter Employee salary:");
				e.setSalary(sc.nextDouble());
				employeeService.save(e);
				System.out.println("Employee is saved...");
			}
			
			case 2 ->{
				System.out.print("Enter Employee Id=");
				int id=sc.nextInt();
				employeeService.getEmployeeById(id);
			}
			
			case 3 -> {
				employeeService.getALLEmployee();
			}
			
			case 4 -> {
				System.out.print("Enter employee ID to update: ");
			    int id = sc.nextInt();
			    Employee e = employeeService.getEmployeeById(id);

			    if (e != null) {
			        sc.nextLine(); // consume leftover newline

			        System.out.print("Enter new Employee Name: ");
			        String name = sc.nextLine();
			        e.setEname(name);

			        System.out.print("Enter new Employee Salary: ");
			        double salary = sc.nextDouble();
			        e.setSalary(salary);

			        employeeService.update(e);
			        System.out.println("Employee updated.");
			    } else {
			        System.out.println("Employee not found.");
			    }
			}
			
			case 5 -> {
				System.out.println("Enter ID to deleted=");
				int id=sc.nextInt();
				employeeService.delete(id);
				System.out.println("Employee deleted.");
			}
			
			case 6 -> {
				System.out.println("Exiting");
				return;
			}

			default -> System.out.println("Invalid choice...");
		}

	}
	}
}
