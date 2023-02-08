package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.entity.Course;
import com.entity.Lesson;
import com.service.CourseService;
import com.service.LessonService;

@Controller
public class LessonController {

	@Autowired
	private LessonService lessonService;
	@Autowired
	private CourseService courseService;
	Course courseWhereLessontoBeAdded =new Course();
	Course courseWhereLessonIsBeingEdited=new Course();
	Lesson lessonToBeEdited=new Lesson();

	@GetMapping("/view-lesson")
	public String showLesson(@RequestParam int id, Model model) {
		Lesson lesson = lessonService.getLesson(id);
		model.addAttribute("lesson", lesson);
		System.out.println("lesson ID , name and video=" + lesson.getId() + " " + lesson.getName() + " "
				+ lesson.getLessonVideo());
		return "view-lesson";
	}

	@GetMapping("/add-lesson")
	public String addlesson(@RequestParam int id, Model model) {

		
		courseWhereLessontoBeAdded = courseService.getCourse(id);
		
		Lesson lessonToBeAdded=new Lesson();
		lessonToBeAdded.setCourse(courseWhereLessontoBeAdded);
		model.addAttribute("lessonToBeAdded",lessonToBeAdded);

		return "add-lesson";
	}

	@PostMapping("/submit-lesson")
	public String addlesson(Lesson lessonToBeAdded) {
		
		lessonToBeAdded.setCourse(courseWhereLessontoBeAdded);
		int courseWhereLessontoBeAddedId = lessonToBeAdded.getCourse().getId();
		System.out.println("lessonToBeAdded.getCourse()"+lessonToBeAdded.getCourse());
		System.out.println("lessonToBeAdded"+lessonToBeAdded);
		lessonService.addLesson(lessonToBeAdded);
         
		return "redirect:/view-course?id="+courseWhereLessontoBeAddedId;
	}
	
	@GetMapping("/edit-lesson")
	public  String editLesson(@RequestParam int id ,Model model) {
		
	    lessonToBeEdited = lessonService.getLesson(id);
		courseWhereLessonIsBeingEdited = lessonToBeEdited.getCourse();
		model.addAttribute("lessonToBeEdited", lessonToBeEdited);
		
		return "edit-lesson";
		
	}
	
	@PostMapping("/submit-editedlesson")
	public String addEditedlesson(Lesson lessonToBeEdited1) {
		
		
		lessonToBeEdited1.setId(lessonToBeEdited.getId());
		lessonToBeEdited1.setCourse(courseWhereLessonIsBeingEdited);
		
		int courseWhereLessonIsBeingEditedId = lessonToBeEdited1.getCourse().getId();
		//System.out.println("lessonToBeEdited1.getCourse()"+lessonToBeEdited.getCourse());
		System.out.println("lessonToBeEdited1"+lessonToBeEdited1);
		lessonService.addLesson(lessonToBeEdited1);
         
		return "redirect:/view-course?id="+courseWhereLessonIsBeingEditedId;
}
}
