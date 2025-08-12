package java8.features;

import java.util.Optional;

public class User {

	public String getUserById(Integer id) {
		if(id==100) {
			return "John";
		}else if(id==101) {
			return "David";
		}else if(id==102) {
			return "Marble";
		}else {
			return null;
		}
	}
	
	public Optional<String> getUserName(Integer id) {
		String name=null;
		if(id==100) {
			name= "John";
		}else if(id==101) {
			name= "David";
		}else if(id==102) {
			name= "Marble";
		}
		return Optional.ofNullable(name);
	}
}
