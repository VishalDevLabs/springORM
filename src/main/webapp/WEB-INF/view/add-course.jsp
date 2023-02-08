<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" isELIgnored="false"%>
    <%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Add a Course Page</title>
</head>
<body>
<form:form action="submit-course" method="POST" modelAttribute="toBeAddedCourse">
<label>Name</label>
<form:input path="name"/>
<br>
<label>Price</label>
<form:input path="price"/>
<br>
<label>Instructor</label>
<form:select path="instructor.id">
<form:options items="${instructorList}" itemLabel="name" itemValue="id"/>
</form:select>
<br>
<br>
<input type="Submit"value="Add">
</form:form>
</body>
</html>