package collection.example;

import java.util.Calendar;
import java.util.Date;

public class CollectionPractical {

//	public static void main(String[] args) {
//		ArrayList<Object> al = new ArrayList<>();
//		al.add("Hari");
//		al.add(100);
//		al.add(145.78f);
//		al.add(null);
//		al.add("Mohan");
//		al.add("Mohan");
//		System.out.println(al);
//		System.out.println(al.size());
//		al.remove(0);
//		System.out.println(al);
//		System.out.println(al.size());
//		
//	}
//	public static void main(String[] args) {
//		ArrayList<Object> l = new ArrayList<Object>();
//		l.add(100);
//		l.add(200);
//		l.add(300);
//		l.add(100);
//		l.add(null);
//		l.add("divyanshu");
//		System.out.println(l);
////		l.add(1, "hari");
////		System.out.println(l);
////		//l.set(0, 50);
////		System.out.println(l);
////		System.out.println(l.contains(700));
////		//System.out.println(l.get(10));
////		System.out.println(l.indexOf(100));
////		System.out.println(l.lastIndexOf(100));
//		l.remove(0);
//		System.out.println(l);
//		System.out.println(l.indexOf(100));
//		System.out.println(l.lastIndexOf(100));
//		System.out.println(l.indexOf(400));//-1 bcz obj is not present
//		
//	}

//	public static void main(String[] args) {
//		List<Object> l=new ArrayList<Object>();
//		l.add(100);
//		l.add(200);
//		l.add(300);
//		System.out.println(l);
//		List<Object> l1=new ArrayList<Object>();
//		l1.add(400);
//		l1.add(500);
//		l1.addAll(l);
//		System.out.println(l1);
//		l.addAll(l1);
//		System.out.println(l);
//		l1.addAll(l);
//		System.out.println(l1);
//	}
//	public static void main(String[] args) {
//		List<Object> l1=new ArrayList<Object>();
//		l1.add(100);
//		l1.add(200);
//		l1.add(300);
//		
//		List<Object> l2=new ArrayList<Object>();
//		l2.add(100);
//		l2.add(200);
//		l2.add(500);
//		l1.retainAll(l2);
//		System.out.println(l1);
//		System.out.println(l2);
//	}
//	public static void main(String[] args) {
//		List<Object> l1 = new ArrayList<Object>();
//		l1.add(100);
//		l1.add(200);
//		l1.add(300);
//		l1.add(400);
//		l1.add(500);
//
//		System.out.println("for loop");
//		for (int i = 0; i < l1.size(); i++) {
//			System.out.print(" " + l1.get(i));
//		}
//		System.out.println("\n for each");
//		
//		for (Object object : l1) {
//			System.out.print(" " + object);
//		}
//		System.out.println("\n iterator");
//
//		Iterator<Object> iterator = l1.iterator();
//		while (iterator.hasNext()) {
////			Object object = (Object) iterator.next();
////			System.out.print(object);
//			System.out.print(" " + iterator.next());
//		}
//		System.out.println("\n list iterator");
//		
//		ListIterator<Object> listIterator = l1.listIterator();
//		while (listIterator.hasNext()) {
//			Object object = (Object) listIterator.next();
//			System.out.print(" " + object);
//		}
//		System.out.println("\n for each method");
//		
//		l1.forEach(i -> {
//			System.out.print(" " + i);
//		});
//	
//	
//	}
//	public static void main(String[] args) {
//		LinkedList<Object> l = new LinkedList<>();
//		l.add(100);
//		l.add(200);
//		l.add(300);
//		l.add(400);
//		
//		System.out.println(l);
//		System.out.println(l.getLast());
//	}
	
//	public static void main(String[] args) {
//		Vector<Integer> v = new Vector<>();
//		v.add(100);
//		v.add(200);
//		v.add(300);
//		v.add(null);
//		
//		System.out.println(v);
//		
//		Enumeration<Integer> elements = v.elements();
//		while (elements.hasMoreElements()) {
//			System.out.print(" "+elements.nextElement());
//			
//		}
//	}
//	public static void main(String[] args) {
//		Stack<Object> s = new Stack<Object>();
//		s.push(10);
//		s.push(20);
//		s.push(30);
//		s.push(40);
//		
//		System.out.println(s);
//		System.out.println(s.pop());
//		System.out.println(s.peek());
//	
//	
//	}
	
//	public static void main(String[] args) {
//		HashSet<Object> hashSet = new HashSet<Object>();
//		hashSet.add("one");
//		hashSet.add("two");
//		hashSet.add("three");
//		hashSet.add("four");
//		hashSet.add("one");
//		hashSet.add(null);
//		System.out.println(hashSet);
//		hashSet.remove("two");
//
//		System.out.println(hashSet);
//		
//		Iterator<Object> iterator = hashSet.iterator();
//		while (iterator.hasNext()) {
//			Object object = (Object) iterator.next();
//			System.out.println(object);
//		}
//	}
//	public static void main(String[] args) {
//		HashSet<Object> l = new HashSet<Object>();
//		l.add(new Student(1, "hari"));
//		l.add(new Student(2, "mohan"));
//		l.add(new Student(3, "ram"));
//		l.add(new Student(4, "sita")); 
//		
//		Iterator<Object> iterator = l.iterator();
//		while (iterator.hasNext()) {
//			Object object = (Object) iterator.next();
//			System.out.println(object);
//		}
//	}
	
//	public static void main(String[] args) {
//		LinkedHashSet<Integer> l = new LinkedHashSet<>();
//		l.add(10);
//		l.add(20);
//		l.add(30);
//		l.add(40);
//		l.add(10);
//		l.add(null);
//		System.out.println(l);
//	}
	
//	public static void main(String[] args) {
//		TreeSet<Object> t = new TreeSet<>();
//		t.add(10);
//		t.add(45);
//		t.add(15);
//		t.add(0);
//		t.add(9);
//		System.out.println(t);
//	}
//	public static void main(String[] args) {
//		HashMap<Integer, String> h = new HashMap<>();
//		h.put(101, "Raja");
//		h.put(102, "John");
//		h.put(103, "Charles");
//		h.put(104, "Orlen");
//
//		System.out.println(h);
//		System.out.println(h.get(101)); // Raja
//		System.out.println(h.get(100)); // null
//
//		Collection<String> values = h.values();
//		for (String string : values) {
//			System.out.println(string);
//		}
//
//		Set<Integer> keySet = h.keySet();
//		for (Integer integer : keySet) {
//			System.out.print(integer);
//			System.out.println(h.get(integer));
//		}
//
//		System.out.println(h.size());
//		System.out.println(h.containsKey(102));
//		System.out.println(h.containsValue("Raja"));
//		h.clear();
//		System.out.println(h.size());
//	}
//	public static void main(String[] args) {
//		TreeMap<String, Integer> t = new TreeMap<String, Integer>();
//		t.put("Raja",101);
//		t.put("ashok",105);
//		t.put("jeetu",108);
//		System.out.println(t);
//	}
//	public static void main(String[] args) {
//		PriorityQueue<String> pq = new PriorityQueue<>();
//		pq.add("john");
//		pq.add("smith");
//		pq.add("orlen");
//		pq.add("charles");
//		System.out.println(pq);
//		System.out.println(pq.element());
//		System.out.println(pq.peek());
//		System.out.println("=====================================");
//		Iterator<String> iterator = pq.iterator();
//		while(iterator.hasNext()) {
//			System.out.println(iterator.next());
//		}
//		pq.remove();
//		System.out.println(pq);
//		pq.poll();
//		System.out.println(pq);
//	}
//	public static void main(String[] args) {
//		ArrayList<Integer> al = new ArrayList<Integer>();
//		al.add(50);
//		al.add(30);
//		al.add(40);
//		al.add(20);
//		al.add(10);
//		
////		Collections.sort(al);
//	
//		Collections.reverse(al);
//		System.out.println(al);
//		
//	}
//	public static void main(String[] args) {
//		ArrayList<Integer> al = new ArrayList<Integer>();
//		CopyOnWriteArrayList<Integer> al = new CopyOnWriteArrayList<Integer>();
//		al.add(2);
//		al.add(3);
//		al.add(6);
//		al.add(8);
//		al.add(1);
//		
//		for (Integer integer : al) {
//			System.out.print(integer+" ");
//			if(integer==3) {
//				al.set(1,10);
//			}
//		}
//		System.out.println();
//		for (Integer integer : al) {
//			System.out.print(integer+" ");
//		}
//	}
//	public static void main(String[] args) {
//		ConcurrentHashMap<Integer, String> cm = new ConcurrentHashMap<Integer, String>();
//		//HashMap<Integer, String> cm = new HashMap<Integer, String>();
//		cm.put(101, "John");
//		cm.put(102, "David");
//		cm.put(103, "Puthy");
//		System.out.println(cm);
//		
//		Set<Integer> keySet = cm.keySet();
//		Iterator<Integer> iterator = keySet.iterator();
//		while(iterator.hasNext()) {
//			System.out.println(iterator.next());
//			cm.put(104, "Harry");
//		}
//		System.out.println(cm);
//	}
//	public static void main(String[] args) {
//		HashMap<String, Integer> hm = new HashMap<String, Integer>();
//		hm.put("ashok", 101);
//		hm.put("raja", 102);
//		hm.put("rani", 103);
//		hm.put(new String("ashok"), 105);
//		
//		System.out.println("HM--size "+hm.size());
//		System.out.println(hm);
//		System.out.println("============================");
//		IdentityHashMap<String, Integer> ihm = new IdentityHashMap<String, Integer>();
//		ihm.put("ashok", 101);
//		ihm.put("raja", 102);
//		ihm.put("rani", 103);
//		ihm.put("ashok", 104);
//		ihm.put(new String("ashok"), 105);
//		System.out.println("IHM--size "+ihm.size());
//		System.out.println(ihm);	
//	}
//	public static void main(String[] args) {
//		java.util.Scanner sc=new java.util.Scanner(System.in);
//		System.out.println("Enter number");
//		int i=sc.nextInt();
//		System.out.println(i);
//		sc.close();
//	}
//	public static void main(String[] args) {
//		String s="java programming course";
//		StringTokenizer st = new StringTokenizer(s," ");
//		while (st.hasMoreTokens()) {
//			System.out.println(st.nextToken());
//		}
//	}
	public static void main(String[] args) {
		Date d=new Date();
		System.out.println(d);
		
		Calendar c=Calendar.getInstance();
		System.out.println(c.get(Calendar.YEAR));
		System.out.println(c.get(Calendar.HOUR_OF_DAY));
		System.out.println(c.get(Calendar.MONTH));
		
		
	}
	
		
	
	
}
