package java8.features;

public class Demo2 {

	public static void main(String[] args) {
		OddEvenNumber on = new OddEvenNumber();
		Thread t = new Thread(on);
		t.start();
	}
}
