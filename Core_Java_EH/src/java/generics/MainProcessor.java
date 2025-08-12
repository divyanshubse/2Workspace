package java.generics;

public class MainProcessor {

	public static void main(String[] args) {
		DataProcessor<String> s = new StringProcessor();
		s.processor("string");
	}
}
