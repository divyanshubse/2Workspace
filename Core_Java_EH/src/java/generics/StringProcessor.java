package java.generics;

public class StringProcessor implements DataProcessor<String> {

	public void processor(String data) {
		System.out.println("Processsor "+data);
	}
	
	
}
