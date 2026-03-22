package project.Architech.controller;

import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import project.Architech.Entity.Student;
import project.Architech.repository.StudentRepository;

@RestController
public class StudentController {

	@Autowired
	StudentRepository repo;

	@GetMapping("/students")
	public ArrayList<Student> getALLStudents() {

		ArrayList<Student> Students = (ArrayList<Student>) repo.findAll();

		return Students;
	}

	@GetMapping("/students/{id}")
	public Student getbyid(@PathVariable int id) {
		Student Student = repo.findById(id).get();
		return Student;

	}

	@PostMapping("student/add")
	@ResponseStatus(code = HttpStatus.CREATED)
	public void craeteStudent(@RequestBody Student student) {
		repo.save(student);

	}
	
	@PutMapping("/student/edit/{id}")
	public Student insert (@PathVariable int id) {
	Student	insert=repo.findById(id).get();
	insert.setName("sisya");
	insert.setPercentage(98);
	repo.save(insert);
	return insert;
	}
	@DeleteMapping("student/delete/{id}")
	public void delete(@PathVariable int id) {
		Student	student=repo.findById(id).get();
	    repo.delete(student);
		
	}

	
	
}
