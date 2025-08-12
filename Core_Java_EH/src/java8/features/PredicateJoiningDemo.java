package java8.features;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

class Employee{
	String name;
	String location;
	String dept;
	public Employee(String name, String location, String dept) {
		super();
		this.name = name;
		this.location = location;
		this.dept = dept;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", location=" + location + ", dept=" + dept + "]";
	}
}
//Task-3 Take a Employee List and print those employee which are working in DB dept and belong to Hyd
public class PredicateJoiningDemo {

	public static void main(String[] args) {
		Employee e1 = new Employee("Raju","Chennai","DevOps");
		Employee e2 = new Employee("Rani","Pune","Networking");
		Employee e3 = new Employee("Ashok","Hyd","DB");
		Employee e4 = new Employee("Ganesh","Delhi","Testing");
		
		List<Employee> employeeList = Arrays.asList(e1,e2,e3,e4);
		Predicate<Employee> p1=(e) -> e.location.equals("Hyd");
		//Predicate<Employee> p2=(e) -> e.dept.equals("DB");
		//Predicate<Employee> p3=(e) -> e.name.startsWith("A");
		
//		Predicate<Employee> p=p1.and(p2);
//		Predicate<Employee> p=p1.or(p2);
//		for (Employee employee : employeeList) {
//			if(p.test(employee)) {
//				System.out.println(employee.name);
//			}
//		}
		for (Employee employee : employeeList) {
			if(p1.test(employee)) {
				System.out.println(employee.name);
			}
		}
	}
}
