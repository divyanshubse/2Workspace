package java8.features;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateDemo {

	public static void main(String[] args) throws ParseException {
		Date d = new Date();
		System.out.println(d);
		
		//convert date to string
//		SimpleDateFormat sdf = new SimpleDateFormat("dd/mm/yyyy");
//		SimpleDateFormat sdf = new SimpleDateFormat("dd/MMM/yyyy");
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		String format = sdf.format(d);
		System.out.println(format);
		
		SimpleDateFormat sdf1 = new SimpleDateFormat("MMMM/dd/yyyy");
		String format1 = sdf1.format(d);
		System.out.println(format1);
		
		//convert string to date
		SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd");
		Date date = sdf2.parse("2025-07-01");
		System.out.println(date);
	}
}
