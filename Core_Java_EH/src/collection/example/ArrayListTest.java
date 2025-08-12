package collection.example;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class ArrayListTest {

	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(100);
		al.add(100);
		al.add(300);
		al.add(400);
		al.add(100);
		al.add(300);
		System.out.println(al);
		
		Set<Integer> ls = new LinkedHashSet<Integer>(al);
		System.out.println(ls);
	}
}
