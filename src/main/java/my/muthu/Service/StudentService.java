package my.muthu.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import my.muthu.Repository.StudentRepo;
import my.muthu.model.Student;

@Service
public class StudentService {
	@Autowired
	StudentRepo studentRepo;

	public List<Student> getallstudent() {
		// TODO Auto-generated method stub
		return studentRepo.findAll();
		
	}
	public Student showStudent(int rollno) {
		 return studentRepo.findById(rollno).orElse(new Student());
		
	}
	public Student showStudentd(int rollno) {
		// TODO Auto-generated method stub
		return studentRepo.findById(rollno).orElse(null);
	}

	public void addstudent(Student student) {
		studentRepo.save(student);
		
	}
	public String updateStudent(Student student) {
		// TODO Auto-generated method stub
		studentRepo.save(student);
		return "Done update";
	}
	public void deleteStudent(int rollno) {
		studentRepo.deleteById(rollno);
		
	}
	public void delete() {
		studentRepo.deleteAll();
		
	}
	public List<Student> getTechnology(String name) {
		// TODO Auto-generated method stub
		return studentRepo.findByGenter(name);
	}
	public List<Student> getGenterAndTechnology(String genter, String Technology) {
		// TODO Auto-generated method stub
		return studentRepo.findByGenterAndTechnology(genter, Technology);
	}
	
	

	

}
