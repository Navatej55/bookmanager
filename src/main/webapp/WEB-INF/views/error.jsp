<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error - Book Manager</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <nav class="navbar">
        <div class="navbar-content">
            <a href="${pageContext.request.contextPath}/" class="navbar-brand">&#128218; BookManager</a>
            <ul class="navbar-links">
                <li><a href="${pageContext.request.contextPath}/">Home</a></li>
                <li><a href="${pageContext.request.contextPath}/authors">Authors</a></li>
                <li><a href="${pageContext.request.contextPath}/books">Books</a></li>
            </ul>
        </div>
    </nav>
    <div class="container fade-in">
        <div class="card empty-state">
            <div class="icon">&#9888;&#65039;</div>
            <h3>Something Went Wrong</h3>
            <p>${errorMessage != null ? errorMessage : 'An unexpected error occurred. Please try again.'}</p>
            <a href="${pageContext.request.contextPath}/" class="btn btn-primary">&#8592; Back to Home</a>
        </div>
    </div>
    <footer class="footer">
        <p>&copy; 2025 Book Manager | Spring Boot Assignment</p>
    </footer>
</body>
</html>
