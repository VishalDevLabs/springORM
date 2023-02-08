package com.controller;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.support.PagedListHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import com.DTO.LessonCountDTO;
import com.entity.Course;
import com.entity.Instructor;
import com.entity.Lesson;
import com.service.CourseService;
import com.service.InstructorService;

@SessionAttributes("lessonCountDTO")
@Controller
public class CourseController {

	@Autowired
	private CourseService courseService;

	@Autowired
	InstructorService instructorService;

//	@GetMapping("/view-course")
//	public String viewCourse(@RequestParam int id,Model model) {
//		Course course = courseService.getCourse(id);
//		model.addAttribute("course", course);
//		//System.out.println("COURSE:"+course+" id="+id);
//		LessonCountDTO lessonCountDTO=new LessonCountDTO();
//		int firstLessonNmbr=0,lastLessonNmbr=0;
//		List<Lesson> lessonList = course.getLesson();
//		if(!lessonList.isEmpty())
//		{
//		Lesson lesson =lessonList.get(0);
//		firstLessonNmbr=lesson.getId();
//		lastLessonNmbr=firstLessonNmbr+lessonList.size()-1;
//		lessonCountDTO.setFirstLessonNmbr(firstLessonNmbr);
//		lessonCountDTO.setLastLessonNmbr(lastLessonNmbr);
//		}
//		model.addAttribute("lessonCountDTO", lessonCountDTO);
//		//System.out.println("lessonCountDTO:"+lessonCountDTO.getFirstLessonNmbr()+" "+lessonCountDTO.getLastLessonNmbr());
//		return "view-course";
//	}
//	
	@GetMapping("/view-course")
	public String viewCourse(@RequestParam int id, Model model, @RequestParam(required = false) String pageNum,
			HttpServletRequest request) {
		PagedListHolder<Lesson> pagedListHolder = new PagedListHolder<Lesson>();
		if (pageNum == null) {
			
			Course course = courseService.getCourse(id);
			List<Lesson> lessonList = course.getLesson();
			pagedListHolder.setSource(lessonList);
			pagedListHolder.setPage(0);
			pagedListHolder.setPageSize(3);
			HttpSession session = request.getSession();
			session.setAttribute("pageList", pagedListHolder);
			session.setAttribute("course", course);
			model.addAttribute("course", course);
			model.addAttribute("pageNum", pageNum);
			LessonCountDTO lessonCountDTO = new LessonCountDTO();
			int firstLessonNmbr = 0, lastLessonNmbr = 0;
			
			if (!lessonList.isEmpty()) {
				Lesson lesson = lessonList.get(0);
				firstLessonNmbr = lesson.getId();
				lastLessonNmbr = firstLessonNmbr + lessonList.size() - 1;
				lessonCountDTO.setFirstLessonNmbr(firstLessonNmbr);
				lessonCountDTO.setLastLessonNmbr(lastLessonNmbr);
			}
			model.addAttribute("lessonCountDTO", lessonCountDTO);

			
		}
		
		else if(pageNum.equals("prev")){
			HttpSession session = request.getSession();
			pagedListHolder= (PagedListHolder<Lesson>)session.getAttribute("pageList");
			pagedListHolder.previousPage();
			
		}
		
		else if(pageNum.equals("next")){
			HttpSession session = request.getSession();
			pagedListHolder= (PagedListHolder<Lesson>)session.getAttribute("pageList");
			pagedListHolder.nextPage();
		}
		
		else {
			HttpSession session = request.getSession();
			pagedListHolder= (PagedListHolder<Lesson>)session.getAttribute("pageList");
			pagedListHolder.setPage(Integer.parseInt(pageNum));
			//int pageNumInt = Integer.parseInt(pageNum);
			session.getAttribute("course");
			model.addAttribute("pageNum", pageNum);

		}
		return "view-course";
	}

	@GetMapping("/add-course")
	public String addCourse(Model model) {

		model.addAttribute("toBeAddedCourse", new Course());
		// InstructorService instructorService=new InstructorServiceImpl();
		List<Instructor> instructorList = instructorService.getInstructorList();
		model.addAttribute("instructorList", instructorList);

		return "add-course";
	}

	@PostMapping("/submit-course")
	public String submitCourse(Course toBeAddedCourse) {

		int addedCourseID = courseService.addCourse(toBeAddedCourse);
		System.out.println("Course in submit course" + toBeAddedCourse);

		return "redirect:/view-course?id=" + addedCourseID;

	}
//	@ResponseBody
//	@GetMapping("/test-pagination")
//	public String TestPagedHolderList(@RequestParam int pageNumber,HttpServletRequest request) {
//		PagedListHolder<Lesson> pagedListHolder=new PagedListHolder<Lesson>();
//		if(pageNumber==0) {
//		Course course = courseService.getCourse(2);
//		List<Lesson> lessonList = course.getLesson();
//		
//		pagedListHolder.setSource(lessonList);
//		pagedListHolder.setPageSize(3);
//		pagedListHolder.setPage(pageNumber);
//		List<Lesson> pageList = pagedListHolder.getPageList();
//		for(Lesson lesson:pageList) {
//			System.out.println("Printing lessons from pageList"+lesson);
//			
//		}
//		
//		HttpSession session = request.getSession();
//		session.setAttribute("pagedListHolder", pagedListHolder);
//		}
//		else {
//		pagedListHolder = (PagedListHolder<Lesson>)request.getSession().getAttribute("pagedListHolder");
//		pagedListHolder.setPage(pageNumber);
//		List<Lesson> pageList = pagedListHolder.getPageList();
//		for(Lesson lesson:pageList) {
//			System.out.println("Printing lessons from pageList"+lesson);
//			
//		}
//		
//		}
//		return "Just Testing PagedListHolder object concept";
//	}

}