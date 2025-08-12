package string;

public class RemoveWhiteSpaces {

//	public static void main(String[] args) {
//		String str="  ja  va st  a r  ";
//		String s=str.replaceAll("\\s", "");
//		System.out.println(s);
//	}
	public static void main(String[] args) {
		String s="  ja  va st  a r  ";
		char ch[]=s.toCharArray();
		int x=removeSpace(ch);
		System.out.println(String.valueOf(ch).subSequence(0, x));
		
	}
	
	public static int removeSpace(char s1[]) {
		int count=0;
		for (int i = 0; i < s1.length; i++) {
			if(s1[i] != ' ') {
				s1[count]=s1[i];
				count++;
			}
		}
		return count;
	}
	
}
