package number.program;

import java.util.Arrays;

public class AnagramNumber {

	public static void main(String[] args) {
		int n1=123;
		int n2=291;
		
		String s1 = String.valueOf(n1);
		String s2= String.valueOf(n2);
		char[] ch1 = s1.toCharArray();
		char[] ch2 = s2.toCharArray();
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		
		if (Arrays.equals(ch1, ch2)) {
			System.out.println("Anagram number");
		} else {
			System.out.println("Not Anagram number");
		}
		
	}
}
