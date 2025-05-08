package com.prowings.student_registration_kafka_producer.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.prowings.model.Student;

import lombok.extern.log4j.Log4j2;

@Service
@Log4j2
public class StudentProducer {

	private final KafkaTemplate<String, Student> kafkaTemplate;

	public StudentProducer(KafkaTemplate<String, Student> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}

	public void sendStudent(Student student) {
		log.info("Sending student to Kafka: {}", student);
		
		kafkaTemplate.send("student-registered-new", student);
	
		log.info("Student sent to Kafka successfully");
	}

}
