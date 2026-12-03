<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Add Flower</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<script src="${pageContext.request.contextPath}/js/flower-validation.js"></script>
</head>
<body>
	<%@ include file="../common/header.jsp" %>
	<div class="main-container">

		<h2 class="page-title">Add New Flower</h2>

		<div class="content-box">

			<div class="form-container">

				<form:form action="${pageContext.request.contextPath}/save-flower"
					method="post" modelAttribute="flower" onsubmit="return validateFlowerForm()">

					<div class="form-group">

						<form:label path="flowerName">Flower Name</form:label>
						<form:input path="flowerName" id="flowerName" placeholder="Enter Flower Name" required="required"/>
					</div>
					<div class="form-actions">

						<a href="${pageContext.request.contextPath}/flower"
							class="btn"> Cancel</a>
						<button type="submit" class="btn btn-primary">Save Flower
						</button>

					</div>
				</form:form>

			</div>

		</div>

	</div>
<%@ include file="../common/footer.jsp" %>
</body>
</html>