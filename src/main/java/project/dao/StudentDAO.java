package project.dao;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;

import project.entities.Student;
@Repository
public class StudentDAO {
	@Autowired
	private HibernateTemplate hibernateTemplate;

	
	
	@Transactional
	public int addStudent(Student student) {
		int pk;
		try {
			pk=(Integer)this.hibernateTemplate.save(student);
			System.out.println("student data inserted successfully in DAO layer");
		}catch(Exception e) {
		   pk=-1;
		   System.out.println("student data insertion failed in DAO layer");
			
		}
		return pk;
	}

}
