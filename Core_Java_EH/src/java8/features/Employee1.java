package java8.features;

public class Employee1
{
	int id;
	String name;
	double salary;
	String country;
	
	public Employee1(int id, String name, double salary, String country) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.country = country;
	}

	@Override
	public String toString() {
		return id+" "+name+" "+salary+" "+country;
	}
	
	
}