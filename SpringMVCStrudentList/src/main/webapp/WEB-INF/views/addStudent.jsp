<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="addAStudent" method="post">

		RN: <input type="text" name="rn"><br> <br> Name: <input
			type="text" name="sname"><br> <br> Course: <input
			type="text" name="course"><br> <br>
		<button type="submit">Submit</button>

		<c:if test="${not empty msg}">
			<script>
				alert("${msg}");
			</script>
		</c:if>
	</form>
	<br><br>
	<a href="viewAllStudent">View Student</a>
</body>
</html>