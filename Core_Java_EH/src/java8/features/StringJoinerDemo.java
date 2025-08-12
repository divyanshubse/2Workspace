package java8.features;

import java.util.StringJoiner;

public class StringJoinerDemo {

	public static void main(String[] args) {
		StringJoiner sj = new StringJoiner("-");
		sj.add("ashok");
		sj.add("it");
		sj.add("java");
		System.out.println(sj);
		
		StringJoiner sj2 = new StringJoiner("-","(",")");
		sj2.add("ashok");
		sj2.add("it");
		sj2.add("java");
		System.out.println(sj2);
	}
}
