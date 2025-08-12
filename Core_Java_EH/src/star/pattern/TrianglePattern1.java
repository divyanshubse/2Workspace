package star.pattern;

public class TrianglePattern1 {

//	public static void main(String[] args) {
//		int n = 5;
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= i; j++) {
//				System.out.print("*"+" ");
//			}
//			System.out.println();
//		}
//	}
	
//	public static void main(String[] args) {
//		int n = 5;
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= n-i; j++) {
//				System.out.print("*"+" ");
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n = 5;
//		for (int i = 1; i <= n; i++) {
//			//print space 	
//			for (int j = 1; j <= i; j++) {
//				System.out.print(" ");
//			}
//			
//			for (int j = 1; j <= n-i; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n = 5;
//		for (int i = 1; i <= n; i++) {
//			//print space 	
//			for (int j = 1; j <= n-i; j++) {
//				System.out.print(" ");
//			}
//			
//			for (int j = 1; j <= i; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n = 4;
//		//int count=1;
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= i; j++) {
//				System.out.print(i-j+1+" ");
//				//count++;
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n=5;
//		for (int i = 0; i < n; i++) {
//			for (int j = 0; j < n-i-1; j++) {
//				System.out.print(" ");
//			}
//			
//			for (int j = 0; j < 2*i+1; j++) {
//				System.out.print("*");
//			}
//			
//			System.out.println();
//		}
//	}
	public static void main(String[] args) {
		int n=5;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n-i-1; j++) {
				System.out.print(" ");
			}
			
			for (int j = 0; j < i; j++) {
				System.out.print("* ");
			}
			
			System.out.println();
		}
	}
}
