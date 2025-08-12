package java8.features;

import java.util.function.Supplier;

public class SupplierDemo {

	public static void main(String[] args) {
		Supplier<String> s = () -> {
			String otp="";
			for (int i = 1; i <= 6; i++) {
				otp=otp+(int)(Math.random()*10);
			}
			return otp;
		};
		
		for (int i = 1; i <= 100; i++) {
			System.out.println(s.get());
		}
	}
}
