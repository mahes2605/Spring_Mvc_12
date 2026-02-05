package project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import project.entities.Student;
import project.services.StudentServices;

@Controller
public class StudentController {
	@Autowired
	private StudentServices studentServices;
	
	
	@RequestMapping(value="/ProcessStudentRegistrationForm",method=RequestMethod.GET)
	public String registerStudent(@ModelAttribute("student")Student student,Model model) {
		
		int pk=this.studentServices.addStudent(student);
		if(pk!=1) {
			System.out.println("student data insertion failed in controller layer");
		}else {
			System.out.println("student data inserted successfully in Controller layer");
		}
		return "Success";
		
	}

}
