package com.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.DTO.SearchDTO;
import com.entity.Course;
import com.entity.Instructor;
import com.service.InstructorService;

@Controller
public class InstructorController {
	
	@Autowired
	InstructorService instructorservice;
	
	@GetMapping("/get-info")
	public String showInstructorData(Model model) {
		List<Instructor> instructorList = instructorservice.getInstructorList();
		model.addAttribute("instructorList", instructorList);
		model.addAttribute("SearchDTO", new SearchDTO());
		for(Instructor inst:instructorList) {
//			List<Course> course = inst.getCourse();
//			for(Course tempCourse:course) {
//			System.out.println("Courses:"+tempCourse.getName()+tempCourse.getPrice()+tempCourse.getId());
//			}
		}
		return "instructor-home";
	}
	@PostMapping("/submit-instructor")
	public String addInstructorData(Instructor instructor) {
		instructorservice.addInstructorData(instructor);
		System.out.println(instructor);
		return "redirect:/get-info";
	}
	@RequestMapping("/add-instructor")
	public String showAddInstructorPage(Model model) {
		
		model.addAttribute("toBeAddedInstructor", new Instructor());
		return "add-Instructor";
	}
	
	@GetMapping("/process-search")
	public String processSearch(@RequestParam int id,Model model) {
		
		if(id<32) {
			return"error-occurred";
		}
		List<Instructor>foundInstructorasList=new ArrayList<Instructor>();
		Instructor foundInstructor = instructorservice.searchInstructor(id);
		foundInstructorasList.add(foundInstructor);
		model.addAttribute("instructorList", foundInstructorasList);
		model.addAttribute("SearchDTO", new SearchDTO());
		return "instructor-home";
	}
		
		@RequestMapping("/delete-instructor")
		public String processDelete(@RequestParam int id) {
			instructorservice.deleteInstructor(id);
			return "redirect:/get-info";

}
		
}
