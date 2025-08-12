//package string;
//
//public class RemoveDuplicateCharacter {
//
//	public static void main(String[] args) {
//		String s="programming";
//		int n=s.length();
//		System.out.println("Old String :"+s);
//		String result="";
//		for (int i = 0; i < n; i++) {
//			boolean found=false;
//			for (int j = 0; j < i; j++) {
////				if (s.charAt(j) == s.charAt(i)) {
////					break;
////				}
//				if(s.charAt(j) == s.charAt(i)) {
//					found=true;
//					break;
//				}
//			}
//			if(!found){
//				result+=s.charAt(i);
//			}
//		}
//		System.out.println("New String :"+result);
//	}
//}
package string;

public class RemoveDuplicateCharacter {

	public static void main(String[] args) {
		String s="programming";
		int n=s.length();
		System.out.println("Old String :"+s);
		String result="";
		for (int i = 0; i < n; i++) {
//			boolean found=false;
			for (int j = 0; j < i; j++) {
				if (s.charAt(j) == s.charAt(i)) {
					break;
				}
				else if(i==j) {
					result+=s.charAt(i);
				}
			}
		}
		System.out.println("New String :"+result);
	}
}
