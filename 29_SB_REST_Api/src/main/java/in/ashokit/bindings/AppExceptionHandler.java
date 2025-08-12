package in.ashokit.bindings;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AppExceptionHandler {

	@ExceptionHandler(value=CourseNotFoundException.class)
	public ResponseEntity<ExInfo> handleCourseException(CourseNotFoundException e){
		String msg=e.getMessage();
		ExInfo ex = new ExInfo();
		ex.setExCode("EXCourse767676");
		ex.setExMsg(msg);
		ex.setExDate(LocalDate.now());
		return new ResponseEntity<ExInfo>(ex, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(value=Exception.class)
	public ResponseEntity<ExInfo> handleException(Exception e){
		String msg=e.getMessage();
		ExInfo ex = new ExInfo();
		ex.setExCode("EX767676");
		ex.setExMsg(msg);
		ex.setExDate(LocalDate.now());
		return new ResponseEntity<ExInfo>(ex, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
