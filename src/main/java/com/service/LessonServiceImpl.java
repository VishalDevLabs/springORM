package com.service;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.DAO.LessonDAO;
import com.entity.Lesson;

@Service
public class LessonServiceImpl implements LessonService {
	
	@Autowired
	private LessonDAO lessonDAO;

	@Transactional
	public Lesson getLesson(int id) {
		Lesson lesson = lessonDAO.getLesson(id);
		return lesson;
	}

	@Transactional
	public void addLesson(Lesson LessonToBeAdded) {
		lessonDAO.addLesson(LessonToBeAdded);
		
	}

}
