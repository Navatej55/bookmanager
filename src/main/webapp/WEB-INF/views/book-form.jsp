<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle} - Book Manager</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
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
    <div class="container fade-in">
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">&#10060; ${errorMessage}</div>
        </c:if>
        <div class="page-header">
            <div>
                <h1>${pageTitle}</h1>
                <p class="subtitle">
                    <c:choose>
                        <c:when test="${book.id == null}">Fill in the details below to add a new book.</c:when>
                        <c:otherwise>Update the book's information below.</c:otherwise>
                    </c:choose>
                </p>
            </div>
        </div>
        <div class="form-container">
            <div class="card">
                <form:form modelAttribute="book"
                           action="${pageContext.request.contextPath}/books/${book.id == null ? 'save' : 'update'}"
                           method="post">
                    <c:if test="${book.id != null}">
                        <form:hidden path="id" />
                    </c:if>
                    <div class="form-group">
                        <label for="title">Title <span class="required">*</span></label>
                        <form:input path="title" id="title" cssClass="form-control" placeholder="Enter book title" />
                        <form:errors path="title" cssClass="field-error" />
                    </div>
                    <div class="form-group">
                        <label for="isbn">ISBN <span class="required">*</span></label>
                        <form:input path="isbn" id="isbn" cssClass="form-control" placeholder="e.g., 978-0451524935" />
                        <form:errors path="isbn" cssClass="field-error" />
                    </div>
                    <div class="form-group">
                        <label for="genre">Genre <span class="required">*</span></label>
                        <form:select path="genre" id="genre" cssClass="form-control">
                            <form:option value="" label="-- Select Genre --" />
                            <form:option value="Fiction" label="Fiction" />
                            <form:option value="Literary Fiction" label="Literary Fiction" />
                            <form:option value="Dystopian Fiction" label="Dystopian Fiction" />
                            <form:option value="Historical Fiction" label="Historical Fiction" />
                            <form:option value="Romance" label="Romance" />
                            <form:option value="Mystery" label="Mystery" />
                            <form:option value="Adventure" label="Adventure" />
                            <form:option value="Modernist" label="Modernist" />
                            <form:option value="Autobiography" label="Autobiography" />
                            <form:option value="Science Fiction" label="Science Fiction" />
                            <form:option value="Fantasy" label="Fantasy" />
                            <form:option value="Non-Fiction" label="Non-Fiction" />
                        </form:select>
                        <form:errors path="genre" cssClass="field-error" />
                    </div>
                    <div class="form-group">
                        <label for="price">Price ($) <span class="required">*</span></label>
                        <form:input path="price" id="price" type="number" step="0.01" min="0.01" cssClass="form-control" placeholder="e.g., 12.99" />
                        <form:errors path="price" cssClass="field-error" />
                    </div>
                    <div class="form-group">
                        <label for="publishedDate">Published Date</label>
                        <form:input path="publishedDate" id="publishedDate" type="date" cssClass="form-control" />
                        <form:errors path="publishedDate" cssClass="field-error" />
                    </div>
                    <div class="form-group">
                        <label for="authorId">Author <span class="required">*</span></label>
                        <form:select path="author.id" id="authorId" cssClass="form-control">
                            <form:option value="" label="-- Select Author --" />
                            <c:forEach var="authorItem" items="${authors}">
                                <form:option value="${authorItem.id}" label="${authorItem.name}" />
                            </c:forEach>
                        </form:select>
                        <form:errors path="author" cssClass="field-error" />
                    </div>
                    <div class="form-actions">
                        <button type="submit" class="btn btn-primary">
                            <c:choose>
                                <c:when test="${book.id == null}">&#10003; Save Book</c:when>
                                <c:otherwise>&#10003; Update Book</c:otherwise>
                            </c:choose>
                        </button>
                        <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">&#10005; Cancel</a>
                    </div>
                </form:form>
            </div>
        </div>
    </div>
    <footer class="footer">
        <p>&copy; 2025 Book Manager | Spring Boot Assignment</p>
    </footer>
</body>
</html>
