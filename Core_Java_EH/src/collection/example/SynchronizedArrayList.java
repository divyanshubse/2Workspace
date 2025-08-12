package collection.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SynchronizedArrayList {

	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<String>();
		List<String> sl = Collections.synchronizedList(al);
		
		Runnable writer = () -> {
            for (int i = 1; i <= 5; i++) {
                sl.add(Thread.currentThread().getName() + " - Item " + i);
                try {
                    Thread.sleep(50); // simulate delay
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };
        
        Thread t1 = new Thread(writer, "Writer-1");
        Thread t2 = new Thread(writer, "Writer-2");
        t1.start();
        t2.start();
        
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
//        synchronized (sl) {
//            System.out.println("Final list content:");
//            for (String item : sl) {
//                System.out.println(item);
//            }
//        }
        
            System.out.println("Final list content:");
            for (String item : sl) {
                System.out.println(item);
            }
        
	}
}
