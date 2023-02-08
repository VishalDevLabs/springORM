package com.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.DAO.InstructorDAO;
import com.entity.Course;
import com.entity.Instructor;

@Service
public class InstructorServiceImpl implements InstructorService {
	@Autowired
	InstructorDAO instructorDAO;

	@Transactional
	public List<Instructor> getInstructorList() {
		List<Instructor> instructorList = instructorDAO.getInstructorList();
		return instructorList;
	}

	@Transactional
	public void addInstructorData(Instructor instructor) {
		instructorDAO.addInstructorData(instructor);
	}

	@Transactional
	public Instructor searchInstructor(int id) {
		Instructor instructor = instructorDAO.processSearch(id);
		return instructor;
	}

	@Transactional
	public void deleteInstructor(int id) {
		instructorDAO.deleteInstructor(id);

	}

}
