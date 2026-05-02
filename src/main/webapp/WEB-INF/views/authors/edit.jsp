<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Author</title>
    <link rel="stylesheet" href="/css/styles.css">
</head>
<body>
<div class="topbar">
    <div class="brand">Library Manager</div>
    <div class="nav">
        <a href="/books">Books</a>
        <a href="/authors">Authors</a>
    </div>
</div>

<main class="container">
    <div class="page-header">
        <h1>Edit Author</h1>
    </div>

    <c:if test="${not empty error}">
        <div class="message error">${error}</div>
    </c:if>

    <form class="panel" action="/authors/update" method="post">
        <input type="hidden" name="id" value="${author.id}">
        <div class="form-grid">
            <div class="field">
                <label for="name">Name</label>
                <input id="name" name="name" value="${author.name}" required>
            </div>
            <div class="field">
                <label for="email">Email</label>
                <input id="email" type="email" name="email" value="${author.email}" required>
            </div>
            <div class="field">
                <label for="country">Country</label>
                <input id="country" name="country" value="${author.country}" required>
            </div>
        </div>
        <div class="actions">
            <button class="button" type="submit">Update Author</button>
            <a class="button secondary" href="/authors">Cancel</a>
        </div>
    </form>
</main>
</body>
</html>
