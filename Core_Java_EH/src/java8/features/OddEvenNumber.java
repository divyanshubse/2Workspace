package java8.features;

public class OddEvenNumber extends Thread{

	@Override
	public void run() {
		int n=5;
		if(n%2==0) {
			System.out.println("Even");
		}else {
			System.out.println("Odd");
		}
		
	}
}
