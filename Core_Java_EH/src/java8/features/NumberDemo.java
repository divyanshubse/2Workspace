package java8.features;

public class NumberDemo {

	public static void main(String[] args) {
		Number n = new Number();
		Thread t = new Thread(n);
		t.start();
	}

}
