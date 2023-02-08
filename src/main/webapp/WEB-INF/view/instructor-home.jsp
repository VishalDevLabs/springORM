<%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" isELIgnored="false"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Welcome to LMS Portal</title>
<!-- CSS only -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-rbsA2VBKQhggwzxH7pPCaAqO46MgnOM80zW1RWuH61DGLwZJEdK2Kadq2F9CUG65" crossorigin="anonymous">
</head>
<body>
<div align="right">
<form:form action="process-search" method="get" modelAttribute="SearchDTO">
<label>Search Instructor</label>
<form:input path="id"/>
<input type ="Submit" value="Search"/>
</form:form>
</div>
<%@include file="menu.jsp" %>
<div align="right">
<a href="/springORM/get-info"> Refresh List</a>
</div>
<table class="table table-bordered">
<thead>
  <tr>
  <!--  <th><font size="6"><font color="blue">Id</font></th>-->
  <th><font size="6"><font color="blue">Instructor Name</font></th>
  <th><font size="6"><font color="blue">Age</font></th>
  <th><font size="6"><font color="blue">Experience</font></th>
  <th><font size="6"><font color="blue">Courses</font></th>
  </tr>
  </thead>
  <tbody>
  <c:forEach var="instructor" items="${instructorList }">
  <tr>
 <!-- <td><b>${instructor.id}</b></td> -->
  <td><b>${instructor.name}</b></td>
  <td><b>${instructor.age}</b></td>
  <td><b>${instructor.experience}</b></td>
  <td>
  <table class="table table-bordered">
  <thead>
  <tr bgcolor="pink">
  <td>Name</td>
  <td>Price</td>
  </tr>
  </thead>
  <tbody>
  <c:forEach var="course" items="${instructor.course}">
  <tr>
  <td><b>${course.name}</b></td>
  <td><b>${course.price}</b></td>
  <td><a href="/springORM/view-course?id=${course.id}"> view</a></td>
  </tr>
  </c:forEach>  
  </td>
  </tbody>
  </table>
  <td><div align="right"><a href="/springORM/delete-instructor?id=${instructor.id}"><b><font color="Red">Delete</font></b></a></div></td>
  </c:forEach>
  </tbody>
</table>
</body>
</html>