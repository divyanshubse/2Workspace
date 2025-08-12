package java8.features;

import java.util.function.BiFunction;

public class Problem1 {

	public static void main(String[] args) {
		BiFunction<Integer,Integer,Integer> bif=(a,b) -> a+b;
		System.out.println(bif.apply(2,5));
	}
}
