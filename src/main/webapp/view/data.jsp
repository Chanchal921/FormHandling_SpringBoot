<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<table border="1">
    <thead>
        <tr>
            <th>S.No</th>
            <th>Name</th>
            <th>Email</th>
            <th>Gender</th>
            <th>Course</th>
            <th>Timings</th>
        </tr>
    </thead>

    <tbody>
    <h1>done se data mila mene student_ok me store kiya</h1>
    <c:forEach items="${done}" var="student_ok" varStatus="index">
        <tr>
            <td>${index.count}</td>
            <td>${student_ok.name}</td>
            <td>${student_ok.email}</td>
            <td>${student_ok.gender}</td>
            <td>${student_ok.course}</td>
            <td>${student_ok.timings}</td>
        </tr>
    </c:forEach>
</tbody>
</table>
<a href="/">View Student</a>
</body>
</html>