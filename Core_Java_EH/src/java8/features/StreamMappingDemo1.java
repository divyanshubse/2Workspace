package java8.features;

import java.util.stream.Stream;

public class StreamMappingDemo1 {

    public static void main(String[] args) {
        // Task: Get emp name and age whose salary >= 50000 using Stream API
        Employee e1 = new Employee("Ashok", 35, 20000.00);
        Employee e2 = new Employee("John", 35, 10000.00);
        Employee e3 = new Employee("Suresh", 42, 150000.00);
        Employee e4 = new Employee("Savita", 28, 5000.00);
        Employee e5 = new Employee("Shreya", 48, 250000.00);

        Stream<Employee> stream = Stream.of(e1, e2, e3, e4, e5);

		/*
		 * stream.filter(employee -> employee.salary >= 50000.00) .map(employee ->
		 * employee.name + "-" + employee.age) .forEach(System.out::println);
		 */
        stream.filter(employee -> employee.salary >= 50000.00)
              .forEach(e -> System.out.println(e.name+"-"+e.age));
    }
}

class Employee {
    String name;
    int age;
    double salary;

    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " " + age + " " + salary;
    }
}
