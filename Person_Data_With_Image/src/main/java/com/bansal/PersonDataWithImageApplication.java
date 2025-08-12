package com.bansal;

import java.io.IOException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.bansal.service.PersonImageService;

@SpringBootApplication
public class PersonDataWithImageApplication {

	public static void main(String[] args) throws IOException{
		ConfigurableApplicationContext ct = 
				SpringApplication.run(PersonDataWithImageApplication.class, args);
		PersonImageService b = ct.getBean(PersonImageService.class);
		
			b.savePerson(1, "Ram", "C:\\Users\\Dell\\Desktop\\m.png");
			b.getImage(1, "C:\\Users\\Dell\\Desktop\\m1.png");
		
	}

}
