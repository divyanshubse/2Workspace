package array.problem;

public class ArrayProblem1 {

	public static void main(String[] args) {
		int x[]= {15,12,16,2,1,0,7,8};
		boolean greator=false;
		for (int i = 0; i < x.length; i++) {
			for (int j = 1; j < x.length; j++) {
				if(x[i]<x[j]) {
					greator=true;
					int elemnt=x[j];
					//break;
					System.out.println(x[i]+"<-->"+x[j]);
				}
			}
		}
		
	}
}
