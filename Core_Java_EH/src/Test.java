import java.util.Arrays;

public class Test {

//	public static void main(String[] args) {
//		int x[]= {10, 20, 30, 2, 0, 8};
//		int a=x[6];
//		int b=x[1];
//		
//		try {
//			int c=b/a;
//			System.out.println(c);
//		}
//		catch(IndexOutOfBoundsException e) {
//	         throw new IndexOutOfBoundsException();
//	      }
//		catch(ArithmeticException e) {
//	         throw e;
//	      }
//	}
	
//	public static void main(String[] args) {
//		try {
//			int x=10/0;
//		}
//		catch(ArithmeticException e) {
//			throw new NullPointerException();
//			//System.out.println(e);
//		}
//	}
//	public static void main(String[] args) {
//		String s1="abcd";
//		String s2="dabc";
//		char ch1[]=s1.toCharArray();
//		char ch2[]=s2.toCharArray();
//		
//		//Arrays.sort(ch1);
//		//Arrays.sort(ch2);
//		if (s1.equals(s2)) {
//			System.out.println("valid");
//		} else {
//			System.out.println("Not valid");
//		}
//	}
	public static void main(String[] args) {
		String s1=new String("hello");
		String s2=new String("hello");
		System.out.println(s1==s2); //false
		System.out.println(s1.equals(s2)); //false
		System.out.println(s1.hashCode()); // same address
		System.out.println(s2.hashCode()); //same address
		String s3="hi";
		String s4="hi";
		System.out.println(s3.hashCode()); // same address
		System.out.println(s4.hashCode()); // same address
		System.out.println(s3.equals(s4)); //true
		System.out.println(s3==s4); //false
		
	}
	
}
