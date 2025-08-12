package java8.features;

interface Vehicle{
	public void start();
	
//	public static void clean() {
//		System.out.println("cleaning started...");
//	}
	public default void clean() {
		System.out.println("cleaning started...");
	}
}
public class Car implements Vehicle{

	public void start() {
		System.out.println("car started...");
	}
	public static void main(String[] args) {
		Car c = new Car();
		//Vehicle.clean();
		c.start();
		c.clean();
		
	}
}
