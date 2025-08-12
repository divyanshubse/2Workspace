package java8.features;

import java.util.Arrays;
import java.util.List;

public class MatchingOperations {

	public static void main(String[] args) {
		Person1 p1 = new Person1("John", "USA");
		Person1 p2 = new Person1("Steve", "Japan");
		Person1 p3 = new Person1("Ashok", "India");
		Person1 p4 = new Person1("Ching", "China");
		
		List<Person1> persons = Arrays.asList(p1,p2,p3,p4);
		
		boolean status1 = persons.stream().anyMatch(p -> p.country.equals("India"));
		System.out.println("Any Indian Available :: "+status1);
		
		boolean status2 = persons.stream().anyMatch(p -> p.country.equals("Canada"));
		System.out.println("Any Canadian Available :: "+status2);
		
		boolean status3 = persons.stream().allMatch(p -> p.country.equals("India"));
		System.out.println("All Person from India :: "+status3);
		
		boolean status4 = persons.stream().noneMatch(p -> p.country.equals("Mexico"));
		System.out.println("No person from mexico :: "+status4);
	}
}

class Person {
	
	String name;
	String country;
	
	public Person(String name, String country) {
		this.name = name;
		this.country = country;
	}
	
	
}