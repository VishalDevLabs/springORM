package com.DAO;

import com.entity.Course;

public interface CourseDAO {
	public Course getCourse(int id);
	public int addCourse(Course toBeAddedCourse);

}
