<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-rbsA2VBKQhggwzxH7pPCaAqO46MgnOM80zW1RWuH61DGLwZJEdK2Kadq2F9CUG65"
	crossorigin="anonymous">
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Add Page</title>
</head>
<body>
	<div class="container-fluid">

		<form:form action="submit-editedlesson" method="POST"
			modelAttribute="lessonToBeEdited">
			<label class="btn btn-info">Lesson Name</label>
			<form:input path="name" />
			<br>
			<label class="btn btn-info">Lesson Text</label>
			<form:textarea path="lessonText" />
			<br>
			<br>
			<label class="btn btn-info">Lesson Video</label>
			<form:input path="lessonVideo" />
			<br>
			<br>
			<label class="btn btn-info">Course Name</label>
			<form:input path="course.name" readonly="true" disabled="true" />
			<br>
			<br>
			<input class="btn btn-warning" type="submit" value="Add">
		</form:form>
	</div>
</body>
</html>