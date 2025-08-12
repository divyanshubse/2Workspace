package in.ashokit.service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import in.ashokit.entity.Address;
import in.ashokit.entity.Employee;
import in.ashokit.repo.AddressRepo;
import in.ashokit.repo.EmployeeRepo;

@Service
public class EmployeeService {

	private EmployeeRepo employeeRepo;
	private AddressRepo addressRepo;
	
	public EmployeeService(EmployeeRepo employeeRepo, AddressRepo addressRepo) {
		this.employeeRepo = employeeRepo;
		this.addressRepo = addressRepo;
	}
	
	public void getEmpById() {
		Optional<Employee> byId = employeeRepo.findById(2);
		if (byId.isPresent()) {
			Employee employee = byId.get();
			System.out.println(employee);
		}
	}
	
	public void saveEmpWithAddr() {
		Employee e = new Employee();
		e.setName("John");
		e.setSalary(1000.00);

		Address a1 = new Address();
		a1.setCity("Hyd");
		a1.setState("TG");
		a1.setType("Present");

		Address a2 = new Address();
		a2.setCity("Banglore");
		a2.setState("KA");
		a2.setType("Permanent");
		
		List<Address> addrList = Arrays.asList(a1,a2);
		e.setAddress(addrList);
		
		a1.setEmployee(e);
		a2.setEmployee(e);
		employeeRepo.save(e);
	}
	
}
