package project.services;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import project.dao.StudentDAO;
import project.entities.Student;
@Service
public class StudentServices {
	@Autowired
	private StudentDAO studentDAO;
	
	@Transactional
	public int addStudent(Student student) {
		int pk=studentDAO.addStudent(student);
		System.out.println("student data inserted successfully in Service layer");
		 return pk;
	}
	

}
