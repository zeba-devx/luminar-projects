<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Admin Login::</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/login.css">
</head>

<body>

	<div class="login-container">

		<div class="login-header">
			<h2>Flower Management System</h2>
			<p>Admin Login</p>
		</div>

		<form:form action="${pageContext.request.contextPath}/login"
			method="post" modelAttribute="login"
			onsubmit="return validateLogin()">

			<div class="form-group">
				<label for="userName">Username</label>
				<form:input path="userName" id="userName"
					placeholder="Enter your username" />
			</div>

			<div class="form-group">
				<label for="password">Password</label>
				<form:password path="password" id="password"
					placeholder="Enter your password" />
			</div>

			<c:if test="${not empty error}">
				<p class="error-message">${error}</p>
			</c:if>

			<button type="submit" class="login-btn">Login</button>

		</form:form>

	</div>

	<script src="${pageContext.request.contextPath}/js/login-validation.js"></script>

</body>
</html>
