package collection.example;

import java.util.ArrayList;
import java.util.Collections;

public class Test {

	public static void main(String[] args) {
		Student s2 = new Student(2, "Sonu", 108);
		Student s3 = new Student(5, "Yash", 110);
		Student s4 = new Student(3, "Vimal", 1100);
		Student s5 = new Student(4, "Vansh", 187);
		Student s1 = new Student(1, "Chhotu", 105);
		
		ArrayList<Student> al = new ArrayList<Student>();
		al.add(s1);
		al.add(s2);
		al.add(s3);
		al.add(s4);
		al.add(s5);
		
		Collections.sort(al);
		
		 for (Student student : al) {
			 System.out.println(student);
		}
		
		
	}

}
