<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!%@ page import="com.entity.Lesson"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Welcome to Lessons</title>
</head>
<body>

	<!%
	Lesson lesson = (Lesson) request.getAttribute("lesson");
	int nextLessonNmbr = lesson.getId() + 1;
	int prevLessonNmbr = lesson.getId() - 1;
	pageContext.setAttribute("nextLessonNmbr", nextLessonNmbr);
	pageContext.setAttribute("prevLessonNmbr", prevLessonNmbr);
	%>
	<h1>
		<div align="center">
			<font color="blue">Welcome to ${lesson.name}</font>
		</div>
	</h1>
	<br>
	<u><div align="center">
			<font size="6" , color="dark pink">Here is your lesson Video</font>
		</div></u>
	<br>
	<font size="5">${lesson.lessonText}</font>
	<br>
	<br>
	<div align="center">${lesson.lessonVideo}</div>
	<br>
	<c:if test="${lesson.id>lessonCountDTO.firstLessonNmbr}">
		<font size="6"><div align="left">
				<a href="/springORM/view-lesson?id=${lesson.id-1}">previous</a>
			</div></font>
	</c:if>
	<c:if test="${lesson.id<lessonCountDTO.lastLessonNmbr}">
		<font size="6"><div align="right">
				<a href="/springORM/view-lesson?id=${lesson.id+1}">next</a>
			</div></font>
	</c:if>
</body>
</html>