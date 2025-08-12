package java8.features;

import java.util.concurrent.Callable;

public class NumberDemo2 {

//	public static void main(String[] args) {
//		//anonymous implementation in java
//		Runnable r=new Runnable() {
//			@Override
//			public void run() {
//				for (int i = 1; i <= 5; i++) {
//					System.out.println(i);
//				}	
//			}
//		};
//		
//		Thread t = new Thread(r);
//		t.start();
//	}
	
	public static void main(String[] args) {
//		Runnable r=()->{
//			for (int i = 1; i <= 5; i++) {
//				System.out.println(i);
//			}
//		};
		Callable r=()->{
			for (int i = 1; i <= 5; i++) {
				System.out.println(i);
			}
		};
		Thread t = new Thread(r);
		t.start();
	}
}
