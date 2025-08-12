package com.bansal.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bansal.entity.Person;
import com.bansal.repo.PersonRepo;

@Service
public class PersonImageService {

	@Autowired
	private PersonRepo personRepo; 
	
	public void savePerson(int id,String name,String imagePath) throws IOException{
		Person p = new Person();
		p.setId(id);
		p.setName(name);
		
		byte imageBytes[]=Files.readAllBytes(Paths.get(imagePath));
		p.setImage(imageBytes);
		personRepo.save(p);
		System.out.println("Person save with image...");
		
	}
	
	public void getImage(Integer id,String outputPath) throws IOException {
		Optional<Person> byId = personRepo.findById(1);
		if (byId.isPresent()) {
			byte[] image = byId.get().getImage();
			Files.write(Paths.get(outputPath), image);
			System.out.println("Image written to disk");
		}
		else
		{
			System.out.println("Person not found...");
		}
	}
	
	
}







