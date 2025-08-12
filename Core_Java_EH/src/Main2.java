import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;

class Parent{
	void display() {
		System.out.println("Parent");
	}
}

class Child extends Parent{
	void display() {
		System.out.println("Child");
	}
}
public class Main2 {

	public static void main(String[] args) {
//		Parent p = new Child();
//		p.display();
		
//		List<String> list = Arrays.asList("a","b","c");
//		list.add("d");
//		System.out.println(list);
		
//		String s1=new String("Java");
//		String s2=new String("Java");
//		System.out.println(s1==s2);
//		System.out.println(s1.equals(s2));
		
//		int numbers[]= {1,2,3,4,5};
//		int sum=Arrays.stream(numbers).filter(n -> n%2==0).sum();
//		System.out.println(sum);
		
		CompletableFuture<String> future = 
				CompletableFuture.supplyAsync(()->"Hello")
				                 .thenApply(s -> s+"World")
				                 .thenApply(String::toUpperCase);
		System.out.println(future.join());
		
		
	}
}
