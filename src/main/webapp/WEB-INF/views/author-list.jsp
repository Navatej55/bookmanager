<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="List of all Authors in the Book Manager application">
    <title>Authors - Book Manager</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <!-- Navigation Bar -->
    <nav class="navbar">
        <div class="navbar-content">
            <a href="${pageContext.request.contextPath}/" class="navbar-brand">&#128218; BookManager</a>
            <ul class="navbar-links">
                <li><a href="${pageContext.request.contextPath}/">Home</a></li>
                <li><a href="${pageContext.request.contextPath}/authors" class="active">Authors</a></li>
                <li><a href="${pageContext.request.contextPath}/books">Books</a></li>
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
                <h1>Authors</h1>
                <p class="subtitle">Manage all authors in your collection</p>
            </div>
            <a href="${pageContext.request.contextPath}/authors/new" class="btn btn-primary">+ Add Author</a>
        </div>

        <!-- Stats -->
        <div class="stats-bar">
            <div class="stat">
                <div class="stat-label">Total Authors</div>
                <div class="stat-value">${authors.size()}</div>
            </div>
        </div>

        <!-- Authors Table -->
        <c:choose>
            <c:when test="${not empty authors}">
                <div class="table-wrapper">
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Name</th>
                                <th>Email</th>
                                <th>Biography</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="author" items="${authors}">
                                <tr>
                                    <td>${author.id}</td>
                                    <td><strong>${author.name}</strong></td>
                                    <td>${author.email}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${author.biography.length() > 80}">
                                                ${author.biography.substring(0, 80)}...
                                            </c:when>
                                            <c:otherwise>${author.biography}</c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>
                                        <div class="actions">
                                            <a href="${pageContext.request.contextPath}/authors/edit/${author.id}" class="btn btn-warning btn-sm">&#9998; Edit</a>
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
                    <div class="icon">&#128100;</div>
                    <h3>No Authors Found</h3>
                    <p>Get started by adding your first author.</p>
                    <a href="${pageContext.request.contextPath}/authors/new" class="btn btn-primary">+ Add Author</a>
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
