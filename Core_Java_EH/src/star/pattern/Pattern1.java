package star.pattern;

public class Pattern1 {

	public static void main(String[] args) {
		int n=4;
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n; j++) {
				System.out.print(" "+j);
			}
			System.out.println();
		}
	}
//	public static void main(String[] args) {
//		int n=4;
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= i; j++) {
//				System.out.print(" "+i);
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n=4;
//		int count=0;
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= i; j++) {
//				count++;
//				System.out.print(count+" ");
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n=5;
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= i; j++) {
//				System.out.print((i)+" ");
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n=5;
//		for (int i = 1; i <= n; i++) {
//			int v=i;
//			for (int j = 1; j <= i; j++) {
//				System.out.print(v+" ");
//				v++;
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n=5;
//		for (int i = 1; i <= n; i++) {
//			for (int j = 5; j >= i; j--) {
//				System.out.print(i+" ");
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n=5;
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= i; j++) {
//				System.out.print((i-j+1)+" ");
//			}
//			System.out.println();
//		}
//	}
}
