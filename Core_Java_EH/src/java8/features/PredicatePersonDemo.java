package java8.features;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

class Person {
	String name;
	int age;

	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + "]";
	}
}
//Task-2 Take list of persons and print persons whose age is >=18 using lambda expression.
public class PredicatePersonDemo {
	public static void main(String[] args) {
		Person p1 = new Person("Raja",45);
		Person p2 = new Person("Rani",35);
		Person p3 = new Person("John",15);
		Person p4 = new Person("Rojy",10);
		
		List<Person> asList = Arrays.asList(p1,p2,p3,p4);
		
//		for (Person person : asList) {
//			if(person.age>=18) {
//				System.out.println(person.toString());
//			}
//		}
		
		Predicate<Person> predicate=p -> p.age>=18;
		for (Person person : asList) {
			if (predicate.test(person)) {
				System.out.println(person.name);
			}
		}
		
	}
}







