package java8.features;

import java.util.Arrays;
import java.util.List;

public class Spliterator {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("sachin","dhoni","rahul","virat");
		java.util.Spliterator<String> spliterator = list.stream().spliterator();
		spliterator.forEachRemaining(n -> System.out.println(n));
	}
}
