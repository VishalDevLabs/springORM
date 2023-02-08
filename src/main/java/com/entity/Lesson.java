package com.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="lesson")
public class Lesson {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="lessonId")
	private int id;
	private String name;
	private int page;
	private String lessonText;
	private String lessonVideo;
	@ManyToOne
	@JoinColumn(name="courseId")
	private Course course;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPage() {
		return page;
	}
	public void setPage(int page) {
		this.page = page;
	}
	public Course getCourse() {
		return course;
	}
	public void setCourse(Course course) {
		this.course = course;
	}
	public String getLessonText() {
		return lessonText;
	}
	public void setLessonText(String lessonText) {
		this.lessonText = lessonText;
	}
	public String getLessonVideo() {
		return lessonVideo;
	}
	public void setLessonVideo(String lessonVideo) {
		this.lessonVideo = lessonVideo;
	}
	@Override
	public String toString() {
		return "Lesson [id=" + id + ", name=" + name + ", page=" + page + ", lessonText=" + lessonText
				+ ", lessonVideo=" + lessonVideo + "]";
	}
	
	
}
