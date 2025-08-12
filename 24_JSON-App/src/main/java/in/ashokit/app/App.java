package in.ashokit.app;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import in.ashokit.binding.Customer;

public class App {
	
	public static void main(String[] args) throws Exception{
		App a = new App();
		//a.convertJavaObjToJson();
		a.convertJsonToJava();
	}

	public void convertJsonToJava() throws Exception {
		File f = new File("cust.json");
		ObjectMapper om = new ObjectMapper();
		Customer value = om.readValue(f, Customer.class);
		System.out.println(value.toString());
	}
	public void convertJavaObjToJson() {
		
		File f = new File("cust.json");
		
		Customer c = new Customer();
		c.setId(100);
		c.setName("Raja");
		c.setPhne(456879l);
		
		ObjectMapper om = new ObjectMapper();
		try {
			om.writeValue(f, c);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
