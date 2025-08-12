package in.ashokit.service;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.stereotype.Service;

import in.ashokit.entity.Passport;
import in.ashokit.entity.Person;
import in.ashokit.repo.PassportRepo;
import in.ashokit.repo.PersonRepo;

@Service
public class PersonPassportService {

	private PersonRepo personRepo;
	private PassportRepo passportRepo;

	public PersonPassportService(PersonRepo personRepo, PassportRepo passportRepo) {
		this.personRepo = personRepo;
		this.passportRepo = passportRepo;
	}

	public void saveData() {
		Passport passport = new Passport();
		passport.setPassportNum("LSDF5987LRT");
		passport.setIssuedAt(LocalDate.now());
		passport.setExpireAt(LocalDate.now().plusYears(10));
		Passport save = passportRepo.save(passport);
		
		Person person1 = new Person();
		person1.setPersonName("Raja");
		person1.setGender("Male");
		person1.setPassport(save);
		personRepo.save(person1);
	}
	
	public void getPerson() {
		Optional<Person> byId = personRepo.findById(1);
		if (byId.isPresent()) {
			System.out.println(byId.get());
			
		}
	}
	
	public void getPassport() {
		Optional<Passport> byId = passportRepo.findById(1);
		if (byId.isPresent()) {
			System.out.println(byId.get());
		}
	}
}
