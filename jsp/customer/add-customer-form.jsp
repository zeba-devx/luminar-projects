<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Add Customer::</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
<script src="${pageContext.request.contextPath}/js/customer-validation.js"></script>
</head>
<body>
	<%@ include file="../common/header.jsp"%>
	<div class="main-container">

		<h2 class="page-title">Add Customer</h2>

		<div class="content-box">

			<div class="form-container">

				<form:form action="${pageContext.request.contextPath}/save-customer"
					method="post" modelAttribute="customer"
					onsubmit="return validateCustomerForm()">

					<div class="form-group">
						<form:label path="custName">Customer Name</form:label>
						<form:input path="custName" 
									id="custName"
									placeholder="Enter Customer Name" 
									required="required" />
					</div>

					<div class="form-group">
						<form:label path="custAddress"> Address</form:label>
						<form:textarea path="custAddress" 
									   id="custAddress" 
									   rows="3" maxlength="250" 
									   placeholder="Enter customer address" 
									   required="required" />
					</div>

					<div class="form-group">
						<form:label path="custPhone"> Phone</form:label>
						<form:input path="custPhone" 
									type="tel" 
									id="custPhone"
									maxlength="10"
									required="required" />
					</div>


					<div class="form-actions">

						<a href="${pageContext.request.contextPath}/customers" class="btn">
							Cancel</a>
						<button type="submit" class="btn btn-primary">Save Customer
						</button>

					</div>
				</form:form>

			</div>

		</div>

	</div>
	<%@ include file="../common/footer.jsp"%>

</body>
</html>