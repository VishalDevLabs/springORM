package com.service;

import com.entity.Course;

public interface CourseService {
	public Course getCourse(int id);

	public int addCourse(Course toBeAddedCourse);


}
