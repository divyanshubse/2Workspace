package seri.deseid;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Test {

	public static void main(String[] args) throws Exception{
		A a = new A();
		FileOutputStream fos=new FileOutputStream("abc.txt");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(a);
		
		FileInputStream fis=new FileInputStream("abc.txt");
		ObjectInputStream ois=new ObjectInputStream(fis);
		A a2=(A)ois.readObject();
		System.out.println(a.hashCode());

		System.out.println(a2.hashCode());
		
		oos.close();
		ois.close();
		
		System.out.println(a2.i);
		System.out.println(a2.j);
	}
}
