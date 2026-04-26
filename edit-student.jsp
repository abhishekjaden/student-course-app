<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Student</title>
    <style>
        body { font-family: sans-serif; background: #f4f7f6; padding: 40px; }
        .form-container { background: white; padding: 20px; border-radius: 8px; max-width: 400px; margin: auto; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        input, select { width: 100%; padding: 10px; margin: 10px 0; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; }
        .btn-save { background: #28a745; color: white; border: none; cursor: pointer; }
    </style>
</head>
<body>
    <div class="form-container">
        <h2>Edit Student</h2>
        <form:form action="/students/save" method="post" modelAttribute="student">
            <label>Name:</label>
            <form:input path="name" required="true" />
            <label>Email:</label>
            <form:input path="email" type="email" required="true" />
            <label>Course:</label>
            <form:select path="course.id">
                <c:forEach var="c" items="${courses}">
                    <form:option value="${c.id}">${c.title}</form:option>
                </c:forEach>
            </form:select>
            <button type="submit" class="btn-save">Save Student</button>
        </form:form>
        <form:hidden path="id" />
    </div>
</body>
</html>