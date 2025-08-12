package java8.features;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
//Task:WAJP to store numbers in ArrayList and sort numbers in descending order.
public class NumberSorting {

	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(5);
		al.add(3);
		al.add(4);
		al.add(1);
		al.add(2);
		
		System.out.println("Before Sort :"+al);
		//Collections.sort(al, new NumberComparator());
		//Collections.sort(al, (i,j) -> i.compareTo(j));
		Collections.sort(al,(i,j)->(i>j)?-1:1);
		
		System.out.println("After Sort :"+al);
		
		
	}
}
class NumberComparator implements Comparator<Integer>{
	
	@Override
	public int compare(Integer i, Integer j) {
		if(i>j) {
			return -1;
		}else if(i<j) {
			return 1;
		}else {
			return 0;
		}
	}
}