<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Authors</title>
    <link rel="stylesheet" href="/css/styles.css">
</head>
<body>
<div class="topbar">
    <div class="brand">Library Manager</div>
    <div class="nav">
        <a href="/books">Books</a>
        <a href="/authors">Authors</a>
        <a href="/h2-console" target="_blank">H2 Console</a>
    </div>
</div>

<main class="container">
    <div class="page-header">
        <h1>Authors</h1>
        <a class="button" href="/authors/new">Add Author</a>
    </div>

    <c:if test="${not empty success}">
        <div class="message success">${success}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="message error">${error}</div>
    </c:if>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Country</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="author" items="${authors}">
            <tr>
                <td>${author.id}</td>
                <td>${author.name}</td>
                <td>${author.email}</td>
                <td>${author.country}</td>
                <td><a class="button small secondary" href="/authors/edit/${author.id}">Edit</a></td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</main>
</body>
</html>
