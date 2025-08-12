//
//public class Main {
//
//	public static void main(String[] args) throws InSufficientException{
//		BankAccount ba = new BankAccount(1000000.00);
//		try {
//			ba.withDraw(100000000000.00);
//		}catch(InSufficientException e) {
//			e.getAmount();
//			System.out.println(e);
//		}
//
//	}
//
//}




// file name: Main.java 
  class Complex { 
    private double re, im;     
    public String toString() { 
        return "(" + re + " + " + im + "i)"; 
    } 
    Complex() { 
        this.re = re; 
        this.im = im; 
    } 
} 
  
public class Main { 
    public static void main(String[] args) { 
        Complex c1 = new Complex(); 
        Complex c2 = new Complex(); 
        System.out.println(c2); 
    } 
}