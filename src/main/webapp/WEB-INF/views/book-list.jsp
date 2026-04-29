<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="List of all Books in the Book Manager application">
    <title>Books - Book Manager</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <!-- Navigation Bar -->
    <nav class="navbar">
        <div class="navbar-content">
            <a href="${pageContext.request.contextPath}/" class="navbar-brand">&#128218; BookManager</a>
            <ul class="navbar-links">
                <li><a href="${pageContext.request.contextPath}/">Home</a></li>
                <li><a href="${pageContext.request.contextPath}/authors">Authors</a></li>
                <li><a href="${pageContext.request.contextPath}/books" class="active">Books</a></li>
                <li><a href="${pageContext.request.contextPath}/books/joined">Books &amp; Authors</a></li>
            </ul>
        </div>
    </nav>

    <!-- Main Content -->
    <div class="container fade-in">

        <!-- Success/Error Messages -->
        <c:if test="${not empty successMessage}">
            <div class="alert alert-success">&#10004; ${successMessage}</div>
        </c:if>
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">&#10060; ${errorMessage}</div>
        </c:if>

        <!-- Page Header -->
        <div class="page-header">
            <div>
                <h1>Books</h1>
                <p class="subtitle">Browse and manage your book collection</p>
            </div>
            <a href="${pageContext.request.contextPath}/books/new" class="btn btn-primary">+ Add Book</a>
        </div>

        <!-- Stats -->
        <div class="stats-bar">
            <div class="stat">
                <div class="stat-label">Total Books</div>
                <div class="stat-value">${books.size()}</div>
            </div>
        </div>

        <!-- Books Table -->
        <c:choose>
            <c:when test="${not empty books}">
                <div class="table-wrapper">
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Title</th>
                                <th>ISBN</th>
                                <th>Genre</th>
                                <th>Price</th>
                                <th>Published</th>
                                <th>Author</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="book" items="${books}">
                                <tr>
                                    <td>${book.id}</td>
                                    <td><strong>${book.title}</strong></td>
                                    <td><code>${book.isbn}</code></td>
                                    <td><span class="badge">${book.genre}</span></td>
                                    <td>$${book.price}</td>
                                    <td>${book.publishedDate}</td>
                                    <td>${book.author.name}</td>
                                    <td>
                                        <div class="actions">
                                            <a href="${pageContext.request.contextPath}/books/edit/${book.id}" class="btn btn-warning btn-sm">&#9998; Edit</a>
                                        </div>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:when>
            <c:otherwise>
                <div class="card empty-state">
                    <div class="icon">&#128214;</div>
                    <h3>No Books Found</h3>
                    <p>Start building your library by adding a book.</p>
                    <a href="${pageContext.request.contextPath}/books/new" class="btn btn-primary">+ Add Book</a>
                </div>
            </c:otherwise>
        </c:choose>
    </div>

    <!-- Footer -->
    <footer class="footer">
        <p>&copy; 2025 Book Manager | Spring Boot Assignment</p>
    </footer>

</body>
</html>
