package generics.java;

public class UserData <K, V> implements Pair<K, V>{
	
	private K name;
	
	private V age;
	
	public UserData(K name, V age) {
		this.name = name;
		this.age = age;
	}

	public K getName() {
		return name;
	}

	public V getAge() {
		return age;
	}
	
	@Override
	public void userNameAndAge() {
		System.out.println(name+" "+age);
	}
}
