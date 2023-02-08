package com.service;

import java.util.List;

import com.entity.Instructor;
public interface InstructorService {
	public List<Instructor> getInstructorList();
	public void addInstructorData(Instructor instructor);
	public Instructor searchInstructor(int id);
	public void deleteInstructor(int id);
	
}
