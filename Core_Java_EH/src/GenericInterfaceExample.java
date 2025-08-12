interface Vehicle<T>{
	void vehicleType(T data);
}

class TwoWheeler implements Vehicle<Integer>{
	@Override
	public void vehicleType(Integer data) {
		System.out.println("Two wheeler "+data);
	}
}

class ThreeWheeler implements Vehicle<String>{
	@Override
	public void vehicleType(String data) {
		System.out.println("Vehicle name "+data);
		
	}
}
// Main class
public class GenericInterfaceExample {
    public static void main(String[] args) {
    	Vehicle<Integer> i=new TwoWheeler();
        i.vehicleType(2);
        Vehicle<String> s=new ThreeWheeler();
        s.vehicleType("bike");
	}
}
