package java8.features;

public class Person1 {
	
	String name;
	String country;
	
	public Person1(String name, String country) {
		this.name = name;
		this.country = country;
	}

	@Override
	public String toString() {
		return "Person [country=" + country + ", name=" + name + "]";
	}
}
