<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-rbsA2VBKQhggwzxH7pPCaAqO46MgnOM80zW1RWuH61DGLwZJEdK2Kadq2F9CUG65"
	crossorigin="anonymous">
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Welcome to Course page</title>
</head>
<body>

	<h1>
		<font color="blue"> ${course.name}</font>
		<br>
		<a href="/springORM/add-lesson?id=${course.id}" class="btn btn-warning">Add Lesson</a>
		<br>
	</h1>
	<c:forEach var="lesson" items="${pageList.pageList}">
		<font size="5"><a href="/springORM/view-lesson?id=${lesson.id}">${lesson.name}</a></font>
		<a href="/springORM/edit-lesson?id=${lesson.id}" class="btn btn-success">Edit</a>
		<br>
	</c:forEach>

	<c:choose>
		<c:when test="${pageList.firstPage}">prev</c:when>
		<c:otherwise>
			<a href="/springORM/view-course?id=${course.id}&pageNum=prev">prev</a>
		</c:otherwise>
	</c:choose>
	<c:forEach begin="0" end="${pageList.pageCount-1}" varStatus="loop">
		<c:choose>
			<c:when test="${loop.index==pageNum}">${pageNum}</c:when>
			<c:otherwise>
				<a
					href="/springORM/view-course?id=${course.id}&pageNum=${loop.index}">${loop.index}</a>
			</c:otherwise>
		</c:choose>

	</c:forEach>
	<c:choose>
		<c:when test="${pageList.lastPage}">next</c:when>
		<c:otherwise>
			<a href="/springORM/view-course?id=${course.id}&pageNum=next">next</a>
		</c:otherwise>
	</c:choose>

</body>
</html>