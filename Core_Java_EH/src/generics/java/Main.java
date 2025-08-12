package generics.java;

public class Main {

	public static void main(String[] args) {
		Container<String> s = new StringContainer<>();
		s.add("divyanshu");
		System.out.println(s.get());
	}

}
