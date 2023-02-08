package com.DAO;

import java.util.List;

import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.entity.Instructor;

@Repository
public class InstructorDAOimpl implements InstructorDAO {

	@Autowired
	private SessionFactory sessionFactory;

	public List<Instructor> getInstructorList() {
		Session session = sessionFactory.getCurrentSession();

		Query<Instructor> query = session.createQuery("FROM Instructor", Instructor.class);
		List<Instructor> instructorlist = query.list();
		for(Instructor instructor:instructorlist) {
			Hibernate.initialize(instructor.getCourse());
		}
		return instructorlist;
	}

	public void addInstructorData(Instructor instructor) {

		Session session = sessionFactory.getCurrentSession();
		session.save(instructor);

	}

	public Instructor processSearch(int id) {
		Session session = sessionFactory.getCurrentSession();
		Instructor instructor = session.get(Instructor.class, id);
		Hibernate.initialize(instructor.getCourse());
		return instructor;
	}
	
	public void deleteInstructor(int id) {
		Session session = sessionFactory.getCurrentSession();
		Instructor instructor = session.get(Instructor.class, id);
		session.delete(instructor);

	}

}
