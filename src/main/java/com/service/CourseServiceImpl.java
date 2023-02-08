package com.service;

import javax.transaction.Transactional;

import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.DAO.CourseDAOImpl;
import com.entity.Course;

@Service
public class CourseServiceImpl implements CourseService{

	@Autowired
	private CourseDAOImpl courseDAOImpl;
	@Transactional
	public Course getCourse(int id) {
		Course course = courseDAOImpl.getCourse(id);
		Hibernate.initialize(course.getLesson());
		return course;
	}
	@Transactional
	public int addCourse(Course toBeAddedCourse) {
		int addedCourseID = courseDAOImpl.addCourse(toBeAddedCourse);
		return addedCourseID;
		
	}
	

}
