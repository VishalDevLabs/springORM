package com.DAO;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.entity.Lesson;

@Repository
public class LessonDAOImpl implements LessonDAO {
	@Autowired
	private SessionFactory sessionFactory;

	public Lesson getLesson(int id) {
		Session session = sessionFactory.getCurrentSession();
		Lesson lesson = session.get(Lesson.class,id);

		return lesson;
	}

	public void addLesson(Lesson LessonToBeAdded) {
		Session session = sessionFactory.getCurrentSession();
		session.saveOrUpdate(LessonToBeAdded);
		
		
	}

}
