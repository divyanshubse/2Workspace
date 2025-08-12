package star.pattern;

public class CharacterPattern {

//	public static void main(String[] args) {
//		int n=5;
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= n; j++) {
//				char ch=(char)('A'+i-1);
//				System.out.print(ch+" ");
//			}
//			System.out.println();
//		}
//		
//	}
//	public static void main(String[] args) {
//		int n=5;
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= n; j++) {
//				char ch=(char)('A'+j-1);
//				System.out.print(ch+" ");
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n=3;
//		char count='A';
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= n; j++) {
//				System.out.print(count+" ");
//				count++;
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n=3;
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= n; j++) {
//				char ch=(char)('A'+i+j-2);
//				System.out.print(ch+" ");
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n=3;
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= n; j++) {
//				//char ch=(char)('A'+i+j-2);
//				System.out.print(i+j-1);
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n=3;
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= i; j++) {
//				char ch=(char)('A'+i-1);
//				System.out.print(ch+" ");
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n=5;
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= i; j++) {
//				char ch=(char)('A'+i+j-2);
//				System.out.print(ch+" ");
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n=5;
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= n; j++) {
//				char ch=(char)('A'+i+j-2);
//				System.out.print(ch+" ");
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n=5;
//		char count='A';
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= i; j++) {
//				System.out.print(count+" ");
//				count++;
//			}
//			System.out.println();
//		}
//	}
//	public static void main(String[] args) {
//		int n=5;
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= i; j++) {
//				char ch=(char)('A'+i+j-2);
//				System.out.print(ch+" ");
//			}
//			System.out.println();
//		}
//	}
	public static void main(String[] args) {
		int n=4;
		for (int i = 1; i <= n; i++) {
			char ch=(char)('A'+n-i);
			for (int j = 1; j <= i; j++) {
				System.out.print(ch+" ");
				ch++;
			}
			System.out.println();
		}
	}
	
}
