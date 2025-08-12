package number.problem;

import java.util.Arrays;

public class AnagramNumber {

	public static void main(String[] args) {
		int n1=204;
		int n2=240;
		String s1=Integer.toString(n1);
		String s2=Integer.toString(n2);
		
		if(s1.length() != s2.length()) {
			System.out.println("Not Anagram Number");
			return;
		}
		char ch1[]=s1.toCharArray();
		char ch2[]=s2.toCharArray();
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		if (Arrays.equals(ch1, ch2)) {
			System.out.println("Anagram Number");
		} else {
			System.out.println("Not a Anagram Number");
		}
	}
}
