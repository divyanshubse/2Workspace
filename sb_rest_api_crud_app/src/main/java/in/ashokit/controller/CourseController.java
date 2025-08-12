package in.ashokit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.ashokit.bindings.Course;
import in.ashokit.service.CourseService;

@RestController
public class CourseController {

	@Autowired
	private CourseService courseService; 
	
	@PostMapping("/course")
	public ResponseEntity<String> createCourse(@RequestBody Course course){
		String status = courseService.upsert(course);
		return new ResponseEntity<String>(status, HttpStatus.CREATED);
	}
	
	@GetMapping("/course/{id}")
	public ResponseEntity<Course> getCourse(@PathVariable("id") Integer id){
		Course byId = courseService.getById(id);
		return new ResponseEntity<Course>(byId, HttpStatus.OK);
	}
	
	@GetMapping("/courses")
	public ResponseEntity<List<Course>> getAllCoursess(){
		List<Course> allCourses = courseService.getAllCourses();
		return new ResponseEntity<List<Course>>(allCourses, HttpStatus.OK);
	}
	
	@PutMapping("/update")
	public ResponseEntity<String> updateCourse(@RequestBody Course c) {
		String upsert = courseService.upsert(c);
		return new ResponseEntity<String>(upsert, HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteCourse(@PathVariable("id") Integer id){
		String deleteById = courseService.deleteById(id);
		return new ResponseEntity<String>(deleteById,HttpStatus.OK);
	}
}



















