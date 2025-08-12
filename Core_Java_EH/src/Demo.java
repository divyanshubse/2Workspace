import java.io.FileNotFoundException;
import java.io.PrintWriter;

class Demo {
	
//	public static void main(String args[]) {
//
//		try {
//			System.out.println("stmt-1");
//			System.out.println("stmt-2");
//			System.out.println("stmt-3");
//
//			try {
//				System.out.println("stmt-4");
//				System.out.println(10/0+"stmt-5");
//				System.out.println("stmt-6");
//			}
//
//			catch (NullPointerException e) {
//				System.out.println("stmt-7");
//			}
//
//			finally {
//				System.out.println("stmt-8");
//			}
//
//			System.out.println("stmt-9");
//
//		}
//
//		catch (Exception e) {
//			System.out.println("stmt-10");
//		}
//
//		finally {
//			System.out.println("stmt-11");
//		}
//
//		System.out.println("stmt-12");
//	}
	public static void main(String[] args) throws FileNotFoundException {
		PrintWriter pw=new PrintWriter("abc.txt");
		pw.println("Hello");
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}