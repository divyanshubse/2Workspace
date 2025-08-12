package java8.features;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;

public class NewDateDemo {

	public static void main(String[] args) {
		LocalDate date = LocalDate.now();
		System.out.println(date);
		
		date=date.plusDays(2);
		System.out.println(date);
		
		 date = date.plusYears(3);
		 System.out.println(date);
		 
		 date = date.plusMonths(3);
		 System.out.println(date);
		 
		 boolean leapYear = LocalDate.parse("2021-12-22").isLeapYear();
		 System.out.println(leapYear);
		 
		 boolean before = LocalDate.parse("2025-07-03").isBefore(LocalDate.parse("2025-06-01"));
		 System.out.println(before);
		 
		 LocalTime now = LocalTime.now();
		 System.out.println(now);
		 now=now.plusHours(2);
		 System.out.println(now);
		 
		 LocalDateTime dateTime = LocalDateTime.now();
		 System.out.println(dateTime);
		 
		 //for date
		 Period between = Period.between(LocalDate.parse("1998-09-03"), LocalDate.now());
		 System.out.println(between);
		 
		 //for time
		 Duration between2 = Duration.between(LocalTime.parse("15:00"), LocalTime.now());
		 System.out.println(between2);
		 
	}

}






