package com.prowings.student_registration_kafka_producer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prowings.model.Student;
import com.prowings.student_registration_kafka_producer.service.StudentProducer;

import lombok.extern.log4j.Log4j2;

@RestController
@RequestMapping("/students")
@Log4j2
public class StudentRegistrationController {
	
	@Autowired
	StudentProducer studentProducer;
	
	 @PostMapping("/register")
	 public ResponseEntity<String> registerStudent(@RequestBody Student student) {
		 
		log.info("Received student registration request: {}", student);
		
		// Send the student object to Kafka topic
		studentProducer.sendStudent(student);
		 
	 return ResponseEntity.ok("Student registered successfully");
	 }

}
