<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Students</title>
</head>
<body>

<h2>Student List</h2>

<table border="1">
    <tr>
        <th>Roll No</th>
        <th>Name</th>
        <th>Course</th>
    </tr>

    <c:forEach var="s" items="${students}">
        <tr>
            <td>${s.rn}</td>
            <td>${s.sname}</td>
            <td>${s.course}</td>
        </tr>
    </c:forEach>

</table>
<br><br>
   <a href="addStudentAgain">Add Again</a>
</body>
</html>