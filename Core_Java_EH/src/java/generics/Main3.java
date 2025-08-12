package java.generics;

public class Main3 {

//	public static void main(String[] args) {
//		//Box<String> box = new Box<>();
//		//box.setValue("Hello");
//		Box<Float> box = new Box<>();
//		box.setValue(3.78f);
//		float value = box.getValue();
//		System.out.println(value);
//		
//	}
	public static void main(String[] args) {
		Pair<String, Integer> p = new Pair<String,Integer>("Age", 30);
		System.out.println(p.getKey()+" "+p.getValue());
		
	}

}
