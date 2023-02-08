package com.service;

import com.entity.Lesson;

public interface LessonService {
public Lesson getLesson(int id);
public void addLesson(Lesson LessonToBeAdded);
}
