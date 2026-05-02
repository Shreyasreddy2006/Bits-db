<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Books</title>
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
        <h1>Books</h1>
        <a class="button" href="/books/new">Add Book</a>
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
            <th>Title</th>
            <th>ISBN</th>
            <th>Genre</th>
            <th>Price</th>
            <th>Author</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="book" items="${books}">
            <tr>
                <td>${book.id}</td>
                <td>${book.title}</td>
                <td>${book.isbn}</td>
                <td>${book.genre}</td>
                <td>${book.price}</td>
                <td>${book.author.name}</td>
                <td><a class="button small secondary" href="/books/edit/${book.id}">Edit</a></td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</main>
</body>
</html>
