package my.muthu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import my.muthu.Service.StudentService;
import my.muthu.model.Student;

@RestController
public class StudentController {
	@Autowired
	StudentService studentservice;
	@GetMapping("/Student")
	public List<Student> getAllStudent(){
		return studentservice.getallstudent();
		
	}
	@GetMapping("Student/{roll}")
	public Student showstudent(@PathVariable("roll") int rollno ) {
		return studentservice.showStudent(rollno);
	}
	@GetMapping("Student/http/{roll}")
	public ResponseEntity<Student> showstudentd(@PathVariable("roll") int rollno ) {
		Student student=studentservice.showStudentd(rollno);
		if(student==null)
		{
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		else {
			return new ResponseEntity<>(student,HttpStatus.OK);
		}
	}
	@PostMapping("/Student")
	public ResponseEntity<String> addStudent(@RequestBody Student student) {
		studentservice.addstudent(student);
		return new ResponseEntity<>("Added...",HttpStatus.CREATED);
		
	}
	@PutMapping("Student")
	public String updateStudent(@RequestBody Student student) {
		return studentservice.updateStudent(student);
		
	}
	@DeleteMapping("Student/{rollno}")
	public String deleteStudent(@PathVariable int rollno) {
		
		studentservice.deleteStudent(rollno);
		return "delete is Done";
	}
	@DeleteMapping("Student/Clear")
	public String delete() {
		studentservice.delete();
		return "clear all data";
	}
	@GetMapping("Student/Name/{name}")
	public List<Student> getTechnology(@PathVariable String name)
	{
		return studentservice.getTechnology(name);
		
	}
	@PostMapping("Student/Filter")
	public List<Student> getGenterAndTechnology(@Param("genter") String genter,
			@Param("Technology") String technology){
		return studentservice.getGenterAndTechnology(genter,technology); 
	}
	
		
	

}
