package java8.features;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamDemo {

//	public static void main(String[] args) {
//		//stream creation approach-1
//		Stream<Integer> stream= Stream.of(1,2,3,4,5);
//		System.out.println(stream);
//		
//		ArrayList<Integer> al = new ArrayList<Integer>();
//		al.add(10);
//		al.add(30);
//		al.add(40);
//		al.add(20);
//		//stream creation approach-2
//		Stream<Integer> stream2 = al.stream();
//		System.out.println(stream2);
//	}
	public static void main(String[] args) {
		List<Integer> asList = Arrays.asList(66,32,45,12,20);
//		for (Integer integer : asList) {
//			if(integer>20) {
//				System.out.println(integer);
//			}
//		}
		
//		Stream<Integer> stream = asList.stream();
//		Stream<Integer> filter = stream.filter(i -> i>20);
//		filter.forEach(i -> System.out.println(i));
		
		//method chaining 
		asList.stream().filter(i -> i>20).forEach(i -> System.out.println(i));
	}
}
