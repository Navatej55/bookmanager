<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Book Manager - A Spring Boot application to manage Books and Authors">
    <title>Book Manager - Home</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <!-- Navigation Bar -->
    <nav class="navbar">
        <div class="navbar-content">
            <a href="${pageContext.request.contextPath}/" class="navbar-brand">&#128218; BookManager</a>
            <ul class="navbar-links">
                <li><a href="${pageContext.request.contextPath}/" class="active">Home</a></li>
                <li><a href="${pageContext.request.contextPath}/authors">Authors</a></li>
                <li><a href="${pageContext.request.contextPath}/books">Books</a></li>
                <li><a href="${pageContext.request.contextPath}/books/joined">Books &amp; Authors</a></li>
            </ul>
        </div>
    </nav>

    <!-- Hero Section -->
    <section class="hero">
        <div class="hero-content fade-in">
            <h1>Book Manager</h1>
            <p>A Spring Boot application to manage your Books and Authors collection. Create, read, and update records with ease.</p>

            <div class="hero-cards">
                <a href="${pageContext.request.contextPath}/authors" class="hero-card">
                    <span class="icon">&#9997;&#65039;</span>
                    <h3>Manage Authors</h3>
                    <p>View, add, and edit author profiles including their biography and contact details.</p>
                </a>

                <a href="${pageContext.request.contextPath}/books" class="hero-card">
                    <span class="icon">&#128214;</span>
                    <h3>Manage Books</h3>
                    <p>Browse the book catalog, add new titles, and update existing book information.</p>
                </a>

                <a href="${pageContext.request.contextPath}/books/joined" class="hero-card">
                    <span class="icon">&#128279;</span>
                    <h3>Books &amp; Authors</h3>
                    <p>View the inner join results showing books alongside their author details.</p>
                </a>
            </div>
        </div>
    </section>

    <!-- Footer -->
    <footer class="footer">
        <p>&copy; 2025 Book Manager | Spring Boot Assignment</p>
    </footer>

</body>
</html>
