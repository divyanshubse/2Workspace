package java8.features;

import java.util.function.Predicate;

public class PredicateDemo {

//	public static void main(String[] args) {
//		Predicate<Integer> p=i-> i>10;
//		System.out.println(p.test(10));
//		System.out.println(p.test(15));
//	}
//	public static void main(String[] args) {
//		String names[]= {"Anushka","Anupama","Deepika","Kajol","Sunny"};
//		for (int i = 0; i <= names.length; i++) {
//			if(names[0]=="a") {
//				System.out.println(names);
//				break;
//			}
//		}
//		System.out.println("Name is not present which start with A");
//	}
//	public static void main(String[] args) {
//		String names[]= {"Anushka","Anupama","Deepika","Kajol","Sunny"};
//		Predicate<String> p=name -> name.charAt(0)=='A';
//		for(String name:names) {
//			if(p.test(name)) {
//				System.out.println(name);
//			}
//		}
//	}
	public static void main(String[] args) {
		String names[]= {"Anushka","Anupama","Deepika","Kajol","Sunny"};
		Predicate<String> p=name -> name.charAt(0)=='A';
		for(String name:names) {
			if(p.test(name)) {
				System.out.println(name);
			}
		}
	}
}
