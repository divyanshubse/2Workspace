package java8.features;

@FunctionalInterface
interface MyInterfaceThree{
	public void m3();
}

public class MyAppThree {
	public static void main(String[] args) {
		MyInterfaceThree mit= () -> System.out.println("m3--method--called");
		mit.m3();
	}
}
