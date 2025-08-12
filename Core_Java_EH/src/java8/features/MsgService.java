package java8.features;

import java.util.Optional;
import java.util.Scanner;

public class MsgService {

//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter user id");
//		int id=sc.nextInt();
//		
//		User u = new User();
//		String userName = u.getUserById(id);
//		
////		String name=userName.toUpperCase()+" Hello";
////		System.out.println(name);
//		
//		if (userName!=null) {
//			String name=userName.toUpperCase()+" Hello";
//			System.out.println(name);
//		} else {
//			System.out.println("Invalid id");
//		}
//		
//		sc.close();
//	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter user id");
		int id=sc.nextInt();
		
		User u = new User();
		
		Optional<String> userName = u.getUserName(id);
		if (userName.isPresent()) {
			String name = userName.get();
			System.out.println(name.toUpperCase()+", Hello");
		} else {
			System.out.println("No Data found");
		}
		
		sc.close();
	}
	
}
