import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test2 {

	public static void main(String[] args) {

		List<String> list= Arrays.asList("sarfraz","Aman","Mohit");
		//Map<String,Integer> map;
//		list.stream().filter().map(n -> n.length()+" "n.name())
//		.forEach(n -> System.out.println());
		
	Map<String, Integer> map = list.stream().collect(Collectors.toMap(e->e,String::length));
	System.out.println(map);	
	}
}
