package java8.features;

@FunctionalInterface
interface MyInterface{
	public void m1();
}

public class MethodRef {
	
	public static void m2() {
		System.out.println("This is m2() called");
	}
	
	public static void main(String[] args) {
		MyInterface mi=MethodRef::m2;
		mi.m1();
//		MyInterface mi=()->System.out.println("M1--method--called");
//		mi.m1();
	}
}
