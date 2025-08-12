package in.ashokit.service;

import java.util.List;

import in.ashokit.bindings.Course;

public interface CourseService {

	public String upsert(Course c);
	
	public Course getById(Integer id);
	
	public List<Course> getAllCourses();
	
	public String deleteById(Integer id);
}
