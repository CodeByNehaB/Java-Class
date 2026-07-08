<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Students</title>
</head>
<body>

<h2>Student List</h2>

<table border="1" cellpadding="10">

    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Course</th>
    </tr>

    <c:forEach items="${students}" var="student">

        <tr>
            <td>${student.id}</td>
            <td>${student.name}</td>
            <td>${student.course}</td>
        </tr>

    </c:forEach>

</table>

<br>

<a href="studentForm">Add Another Student</a>

</body>
</html>