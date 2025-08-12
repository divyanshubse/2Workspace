package collection.example;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Demo {

	public static void main(String[] args) {
		ArrayList<Student> l = new ArrayList<>();
		l.add(new Student(1, "hari"));
		l.add(new Student(2, "mohan"));
		l.add(new Student(3, "ram"));
		l.add(new Student(4, "sita"));
		for (Student student : l) {
			System.out.println(student.toString());
		}
		//print in reverse order
//		for(int i=l.size()-1; i>=0;i--) {
//			System.out.println(l.get(i));
//		}
		
		ListIterator<Student> listIterator = l.listIterator();
		while (listIterator.hasNext()) {
			Student student = (Student) listIterator.next();
			//System.out.println(student);
		}
		
		while (listIterator.hasPrevious()) {
			Student student = (Student) listIterator.previous();
			System.out.println(student);
		}
	}
}
