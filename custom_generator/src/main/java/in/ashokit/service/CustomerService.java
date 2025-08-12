package in.ashokit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.entity.Customer;
import in.ashokit.repo.CustomerRepo;

@Service
public class CustomerService {

	@Autowired
	private CustomerRepo customerRepo;  
	
	public Customer addCustomer(Customer customer) {
		return customerRepo.save(customer);
	}
	
	public List<Customer> getAllCustomer(){
		return customerRepo.findAll();
	}
}
