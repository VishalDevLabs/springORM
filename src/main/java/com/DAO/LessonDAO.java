package com.DAO;

import com.entity.Lesson;

public interface LessonDAO {

	public Lesson getLesson(int id);
	public void addLesson(Lesson LessonToBeAdded);

}
