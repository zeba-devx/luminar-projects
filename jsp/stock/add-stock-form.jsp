<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Add Stock::</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
	<script src="${pageContext.request.contextPath}/js/stock-validation.js"></script>
</head>
<body>
	<%@ include file="../common/header.jsp"%>
	<div class="main-container">

		<div class="content-box">

			<h2>Add Flower Rate</h2>

			<div class="form-container">

				<form:form action="${pageContext.request.contextPath}/save-stock"
					method="post" modelAttribute="stockHistory"
					onsubmit="return validateStockForm()">

					<div class="form-group">

						<form:label path="flower.flowerId">Select Flower</form:label>

						<form:select path="flower.flowerId" id="flowerId"
							required="required">

							<form:option value="" label="-- Select Flower --" />

							<form:options items="${flowers}" itemValue="flowerId"
								itemLabel="flowerName" />

						</form:select>

					</div>

					<div class="form-group">
						<form:label path="stockDate"> Date</form:label>
						<form:input path="stockDate" type="date" id="stockDate"
							required="required" />
					</div>

					<div class="form-group">
						<form:label path="stockOnDate">Stock</form:label>
						<form:input path="stockOnDate" type="number" id="stockOnDate"
							step="0.01" required="required" />
					</div>

					<div class="form-actions">
						<a href="${pageContext.request.contextPath}/flower" class="btn">Cancel</a>

						<button type="submit" class="btn btn-primary">Save Stock</button>
					</div>

				</form:form>
			</div>
		</div>
	</div>
	<%@ include file="../common/footer.jsp"%>

</body>
</html>