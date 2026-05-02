<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Book</title>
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
        <h1>Add Book</h1>
    </div>

    <c:if test="${not empty error}">
        <div class="message error">${error}</div>
    </c:if>

    <form class="panel" action="/books/save" method="post">
        <div class="form-grid">
            <div class="field">
                <label for="title">Title</label>
                <input id="title" name="title" value="${book.title}" required>
            </div>
            <div class="field">
                <label for="isbn">ISBN</label>
                <input id="isbn" name="isbn" value="${book.isbn}" required>
            </div>
            <div class="field">
                <label for="genre">Genre</label>
                <input id="genre" name="genre" value="${book.genre}" required>
            </div>
            <div class="field">
                <label for="price">Price</label>
                <input id="price" type="number" min="0" step="0.01" name="price" value="${book.price}" required>
            </div>
            <div class="field">
                <label for="author">Author</label>
                <select id="author" name="author.id" required>
                    <option value="">Select author</option>
                    <c:forEach var="author" items="${authors}">
                        <option value="${author.id}">${author.name}</option>
                    </c:forEach>
                </select>
            </div>
        </div>
        <div class="actions">
            <button class="button" type="submit">Save Book</button>
            <a class="button secondary" href="/books">Cancel</a>
        </div>
    </form>
</main>
</body>
</html>
