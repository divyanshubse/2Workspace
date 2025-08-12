package java8.features;

import java.util.Arrays;
import java.util.List;

public class StreamSlicingDemo {

	public static void main(String[] args) {
		List<String> javaCourses = Arrays.asList("spring","core java","adv java","springboot","microservices","hibernate");
//		javaCourses.stream().limit(3).forEach(c -> System.out.println(c));
//		javaCourses.stream().skip(2).forEach(c -> System.out.println(c));
		List<String> names = Arrays.asList("raja","rani","raja","rani","ashok");
		names.stream().distinct().forEach(c -> System.out.println(c));
	}
}
