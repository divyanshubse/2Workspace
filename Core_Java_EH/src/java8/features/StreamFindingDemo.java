package java8.features;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamFindingDemo {

	public static void main(String[] args) {
		Person1 p1 = new Person1("John","USA");
		Person1 p2 = new Person1("David","CANADA");
		Person1 p3 = new Person1("Charley","UK");
		Person1 p4 = new Person1("Ashok","INDIA");
		Person1 p5 = new Person1("Kumar","INDIA");
		List<Person1> list = Arrays.asList(p1,p2,p3,p4,p5);
		//finding demo
//		  Optional<Person1> findFirst = list.stream() .filter(p ->
//		  p.country.equals("INDIA")) .findFirst();
//		 
//		Optional<Person1> findFirst = list.stream()
//                .filter(p -> p.country.equals("INDIA"))
//                .findAny();
//		if(findFirst.isPresent()) {
//			System.out.println(findFirst.get());
//		}
		//Collector demo
//		List<Person1> indian = list.stream().filter(p -> p.country.equals("INDIA"))
//		             .collect(Collectors.toList());
		Set<Person1> indian = list.stream().filter(p -> p.country.equals("INDIA"))
        .collect(Collectors.toSet());
		//System.out.println(indian.size());
		//indian.forEach(i -> System.out.println(i));
		System.out.println(indian);
	}
}
