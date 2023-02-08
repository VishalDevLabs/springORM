<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Add Instructor Page</title>
</head>
<body>
<form:form action="submit-instructor" method="POST" modelAttribute="toBeAddedInstructor">
<label>Name</label>
<form:input path="name"/>
<br>
<label>Age</label>
<form:input path="age"/>
<br>
<label>Experience</label>
<form:input path="experience"/>
<br>
<input type="Submit"value="Add">

</form:form>
</body>
</html>