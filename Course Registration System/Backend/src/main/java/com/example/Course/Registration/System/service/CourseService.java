package com.example.Course.Registration.System.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.Course.Registration.System.model.Course;
import com.example.Course.Registration.System.model.CourseRegistry;
import com.example.Course.Registration.System.repository.CourseRegistryRepository;
import com.example.Course.Registration.System.repository.CourseRepository;

@Service
public class CourseService {
	
	@Autowired
	private CourseRepository courseRepo;
	
	@Autowired
	private CourseRegistryRepository courseRegistryRepo;

	public List<Course> availableCourses() {
		return courseRepo.findAll();
	}

	public String enrollCourse(String name, String emailId , String courseName) {
		CourseRegistry cr = new CourseRegistry(name,emailId,courseName);
		courseRegistryRepo.save(cr);  
		return "Congratulations! "+name+"  Enrollment Successful for "+courseName;
	}

	public List<CourseRegistry> enrolledStudents() {
		return courseRegistryRepo.findAll();
	}

}
