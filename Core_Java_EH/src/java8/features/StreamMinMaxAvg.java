package java8.features;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamMinMaxAvg {
	//Write a java program to get MAX, MIN and AVG salary from given employees data using Stream API.
	public static void main(String[] args) {
		Employee1 e1 = new Employee1(1,"Robert",26500.0,"USA");
		Employee1 e2 = new Employee1(2,"John",16500.0,"INDIA");
		Employee1 e3 = new Employee1(3,"Steve",46500.0,"USA");
		Employee1 e4 = new Employee1(4,"David",36500.0,"INDIA");
		Employee1 e5 = new Employee1(5,"Cathy",25500.0,"CHINA");
		
		List<Employee1> list = Arrays.asList(e1,e2,e3,e4,e5);
		Optional<Employee1> max = list.stream()
				       .collect(Collectors.maxBy(Comparator.comparing(e -> e.salary)));
		System.out.println("Max Salary :: "+max.get().salary);
		
		Optional<Employee1> min = list.stream()
				.collect(Collectors.minBy(Comparator.comparing(e -> e.salary)));
		System.out.println("Min Salary :: "+min.get().salary);
		
		Double avgSalary = list.stream().collect(Collectors.averagingDouble(e -> e.salary));
		System.out.println(avgSalary);
		
		//grouping using stram api
		Map<String, List<Employee1>> data = list.stream().collect(Collectors.groupingBy(e -> e.country));
		System.out.println(data);
		
	}
}


