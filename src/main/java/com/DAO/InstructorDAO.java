package com.DAO;

import java.util.List;

import com.entity.Instructor;

public interface InstructorDAO {
	
	public List<Instructor> getInstructorList();
	
	public void addInstructorData(Instructor instructor);
	
	public Instructor processSearch(int id);

	public void deleteInstructor(int id);
	
	}

