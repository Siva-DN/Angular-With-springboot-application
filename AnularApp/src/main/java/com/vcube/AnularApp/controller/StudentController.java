package com.vcube.AnularApp.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.AnularApp.Entity.StudentEntity;
import com.vcube.AnularApp.Exception.ResourceNotFoundException;
import com.vcube.AnularApp.repo.StudentRepository;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class StudentController {

	@Autowired
	StudentRepository studentRepository;

	@PostMapping
	public StudentEntity createData(@RequestBody StudentEntity se) {
		System.out.println(se);
		return this.studentRepository.save(se);
	}

	@GetMapping
	public List<StudentEntity> getAllStudents() {
		return this.studentRepository.findAll();
	}

//	@GetMapping
//	public List<StudentEntity> getAllStudents() {
//		return this.studentRepository.findAll();
//	}
	@DeleteMapping("/{id}")
	public Map deleteById(@PathVariable(value = "id") Long id) throws ResourceNotFoundException {
		StudentEntity student = studentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("student not found for this id::" + id));

		studentRepository.delete(student);

		Map<String, Boolean> response = new HashMap<>();

		response.put("deleted", Boolean.TRUE);
		return response;
	}

	@GetMapping("/{id}")
	public ResponseEntity getById(@PathVariable(value = "id") Long id) throws ResourceNotFoundException {
		StudentEntity student = studentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("student not found for this id::" + id));

		return ResponseEntity.ok().body(student);
	}

	@PutMapping("/{id}")
	public ResponseEntity updateData(@PathVariable(value = "id") Long id, @RequestBody StudentEntity se)
			throws ResourceNotFoundException {
		StudentEntity se1 = studentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("student not found for this id::" + id));
		se1.setFirstName(se.getFirstName());
		se1.setLastName(se.getLastName());
		final StudentEntity updatedStudent = studentRepository.save(se1);

		return ResponseEntity.ok(updatedStudent);
	}

}
