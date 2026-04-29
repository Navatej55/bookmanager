<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Add or Edit Author - Book Manager">
    <title>${pageTitle} - Book Manager</title>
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

        <!-- Error Message -->
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">&#10060; ${errorMessage}</div>
        </c:if>

        <!-- Page Header -->
        <div class="page-header">
            <div>
                <h1>${pageTitle}</h1>
                <p class="subtitle">
                    <c:choose>
                        <c:when test="${author.id == null}">Fill in the details below to add a new author.</c:when>
                        <c:otherwise>Update the author's information below.</c:otherwise>
                    </c:choose>
                </p>
            </div>
        </div>

        <!-- Author Form -->
        <div class="form-container">
            <div class="card">
                <form:form modelAttribute="author"
                           action="${pageContext.request.contextPath}/authors/${author.id == null ? 'save' : 'update'}"
                           method="post">

                    <!-- Hidden ID field for updates -->
                    <c:if test="${author.id != null}">
                        <form:hidden path="id" />
                    </c:if>

                    <!-- Name -->
                    <div class="form-group">
                        <label for="name">Name <span class="required">*</span></label>
                        <form:input path="name" id="name" cssClass="form-control" placeholder="Enter author's full name" />
                        <form:errors path="name" cssClass="field-error" />
                    </div>

                    <!-- Email -->
                    <div class="form-group">
                        <label for="email">Email <span class="required">*</span></label>
                        <form:input path="email" id="email" type="email" cssClass="form-control" placeholder="Enter email address" />
                        <form:errors path="email" cssClass="field-error" />
                    </div>

                    <!-- Biography -->
                    <div class="form-group">
                        <label for="biography">Biography</label>
                        <form:textarea path="biography" id="biography" cssClass="form-control" placeholder="Write a short biography..." rows="4" />
                        <form:errors path="biography" cssClass="field-error" />
                    </div>

                    <!-- Form Actions -->
                    <div class="form-actions">
                        <button type="submit" class="btn btn-primary">
                            <c:choose>
                                <c:when test="${author.id == null}">&#10003; Save Author</c:when>
                                <c:otherwise>&#10003; Update Author</c:otherwise>
                            </c:choose>
                        </button>
                        <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">&#10005; Cancel</a>
                    </div>
                </form:form>
            </div>
        </div>
    </div>

    <!-- Footer -->
    <footer class="footer">
        <p>&copy; 2025 Book Manager | Spring Boot Assignment</p>
    </footer>

</body>
</html>
