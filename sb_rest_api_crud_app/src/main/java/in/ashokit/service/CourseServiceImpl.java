package in.ashokit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.bindings.Course;
import in.ashokit.repo.CourseRepo;

@Service
public class CourseServiceImpl implements CourseService {

	@Autowired
	private CourseRepo courseRepo; 
	
	@Override
	public String upsert(Course c) {
		Course save = courseRepo.save(c);
		return save+" Course is saved";
	}

	@Override
	public Course getById(Integer id) {
		Optional<Course> byId = courseRepo.findById(id);
		if (byId.isPresent()) {
			return byId.get();
		}
		return null;
	}

	@Override
	public List<Course> getAllCourses() {
		List<Course> all = courseRepo.findAll();
		return all;
	}

	@Override
	public String deleteById(Integer id) {
		courseRepo.deleteById(id);
		return "Course is deleted";
	}

}
