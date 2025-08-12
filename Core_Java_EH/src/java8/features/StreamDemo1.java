package java8.features;

import java.util.stream.Stream;

public class StreamDemo1 {

	public static void main(String[] args) {
		User u1 = new User("John",24);
		User u2 = new User("Rossy",35);
		User u3 = new User("Virat",17);
		User u4 = new User("Ashok",32);
		User u5 = new User("Charles",28);
		
		Stream<User> stream = Stream.of(u1,u2,u3,u4,u5);
		//stream.filter(u -> u.age >=18).forEach(u -> System.out.println(u));
//		stream.filter(u -> u.name.startsWith("A")).forEach(u -> System.out.println(u));
		stream.filter(u -> u.age >=18 && u.name.startsWith("A")).forEach(u -> System.out.println(u));
		
		
	}
}

class User{
	String name;
	int age;
	
	User(String name, int age) {
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return name+" "+age;
	}
	
}