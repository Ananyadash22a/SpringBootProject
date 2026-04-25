package demo1.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import demo1.SpringBootProject1Application;
import demo1.SpringRepository.StudentRepository;
import demo1.dto.StudentDto;
import demo1.exceptionHandling.InvalidID;
import demo1.pojo.Student;
import demo1.service.StudentService;

@RestController
public class StudentController {

//	@Autowired
//	private StudentRepository repository;

	@Autowired
	private StudentService service;

	@ExceptionHandler(value = Exception.class)
	public String handledexception(Exception e) {
		return e.getMessage() + " exception handled ";
	}

	@ExceptionHandler
	public String handleInvalidID(InvalidID ex) {
		return ex.getMessage();
	}
	
	@GetMapping("/getone")
	public String fetchone(@RequestParam int id) throws InvalidID {
	Student student=service.findOne(id).orElseThrow(()->new InvalidID("Invalid id"));
	return "welcome " + student.getName();
	}
	
//	@PostMapping("/save")
//	public Student save1(@RequestBody StudentDto studentdto) {
//		return service.save(studentdto).orElseThrow(() -> new RuntimeException("data not saved"));
//	}

	@GetMapping("/login")
	public String login() {
		return "Welcome to login page";
	}

	@GetMapping("/profile")
	public String profile() {
		return "Welcome to Profile page";
	}

	@GetMapping("/setting")
	public String setting() {
		return "Welcome to settings page";
	}
	
	
	// Requestparam is used to read query paramaters
//	@GetMapping("/getone")
//	public Student fetchone(@RequestParam int id) {
//		Student student=repository.findById(id).orElseThrow(()->new RuntimeException("Invalid ID"));
//		return student;	
//		
//	}

	// Pathvariable extracts the value from url path
//	@GetMapping("/getone/{id}")
//	public Student fetchone(@PathVariable int id) {
//		Student student=repository.findById(id).orElseThrow(()->new RuntimeException("Invalid ID"));
//		return student;	
//		
//	}
//	
//	@GetMapping("/getall")
//	public List<Student> fetchAll() {
//		List<Student> list=repository.findAll();
//		return list;
//	}

}
