package collection.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class EmployeeDemo {

	public static void main(String[] args) {
		ArrayList<Employee> al = new ArrayList<Employee>();
		al.add(new Employee(1,"Honey",101));
		al.add(new Employee(5,"Kohali",115));
		al.add(new Employee(3,"Anil",108));
		al.add(new Employee(2,"Nana",124));
		al.add(new Employee(4,"Tiger",120));
		
//		Collections.sort(al, new EmployeeIdComparator());
//		Collections.sort(al, new EmployeeNameComparator());

//		Collections.sort(al, new Comparator<Employee>() {
//			@Override
//			public int compare(Employee e1, Employee e2) {
////				return e1.id-e2.id;
//				return e1.name.compareTo(e2.name);
//
//			}
//		});
		
		Collections.sort(al, new Comparator<Employee>() {
			@Override
			public int compare(Employee e1, Employee e2) {
				if (e1.id < e2.id) {
					return 1;
				} else if(e1.id > e2.id){
					return -1;
				}
				else {
					return 0;
				}
			}
		});
		
		for(Employee e:al) {
			System.out.println(e);
		}
	}
}
