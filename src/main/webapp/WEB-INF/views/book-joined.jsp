<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Books &amp; Authors (Inner Join) - Book Manager</title>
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
                <li><a href="${pageContext.request.contextPath}/books/joined" class="active">Books &amp; Authors</a></li>
            </ul>
        </div>
    </nav>
    <div class="container fade-in">
        <div class="page-header">
            <div>
                <h1>Books &amp; Authors (Inner Join)</h1>
                <p class="subtitle">Results from a custom JPQL INNER JOIN query between Book and Author entities</p>
            </div>
        </div>
        <div class="stats-bar">
            <div class="stat">
                <div class="stat-label">Joined Records</div>
                <div class="stat-value">${books.size()}</div>
            </div>
        </div>
        <c:choose>
            <c:when test="${not empty books}">
                <div class="table-wrapper">
                    <table>
                        <thead>
                            <tr>
                                <th>Book ID</th>
                                <th>Book Title</th>
                                <th>ISBN</th>
                                <th>Genre</th>
                                <th>Price</th>
                                <th>Author ID</th>
                                <th>Author Name</th>
                                <th>Author Email</th>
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
                                    <td>${book.author.id}</td>
                                    <td><strong>${book.author.name}</strong></td>
                                    <td>${book.author.email}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:when>
            <c:otherwise>
                <div class="card empty-state">
                    <div class="icon">&#128279;</div>
                    <h3>No Results</h3>
                    <p>No joined records found.</p>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
    <footer class="footer">
        <p>&copy; 2025 Book Manager | Spring Boot Assignment</p>
    </footer>
</body>
</html>
