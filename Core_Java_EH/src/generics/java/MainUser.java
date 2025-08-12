package generics.java;

public class MainUser {

	public static void main(String[] args) {
		UserData<String, Integer> u = 
				new UserData<String, Integer>("Divyanshu",25);
		u.userNameAndAge();
		
		UserData<Float, Character> u2 =
				new UserData<Float, Character>(38.56f,'B');
		u2.userNameAndAge();
	}
}
