package com.DAO;

import java.io.Serializable;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.entity.Course;

@Repository
public class CourseDAOImpl implements CourseDAO {
	
	@Autowired
	private SessionFactory sessionFactory;

	public Course getCourse(int id) {
		
		
		Session session = sessionFactory.getCurrentSession();
		Course course = session.get(Course.class,id);
		return course;
	}

	public int addCourse(Course toBeAddedCourse) {
		Session session = sessionFactory.getCurrentSession();
		int addedCourseID = (Integer) session.save(toBeAddedCourse);
		return addedCourseID;
		
	}

}
