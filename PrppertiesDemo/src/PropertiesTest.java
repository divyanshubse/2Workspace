import java.io.FileInputStream;
import java.util.Properties;

public class PropertiesTest {

	public static void main(String[] args) throws Exception {
		FileInputStream fis = new FileInputStream("db.properties");
		Properties p = new Properties();
		p.load(fis);
		System.out.println(p);
		String s1 = p.getProperty("uname");
		String s2 = p.getProperty("password");
		System.out.println("Username: "+s1);
		System.out.println("Password: "+s2);
		//fis.close();
	}
}
