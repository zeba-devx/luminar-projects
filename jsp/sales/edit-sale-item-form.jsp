<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Edit Sale Item::</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
<script src="${pageContext.request.contextPath}/js/sale-item-validation.js"></script>
</head>
<body>
	<%@ include file="../common/header.jsp"%>
	<div class="main-container">

		<div class="content-box">

			<h2>Edit Sale Item</h2>

			<div class="form-container">

				<form:form
					action="${pageContext.request.contextPath}/update-sale-item"
					method="post" modelAttribute="saleItem"
					onsubmit="return validateSaleItemEditForm()">

					<form:hidden path="salesItemId" />

					<div class="form-group">
						<label>Flower Name</label> <input type="text"
							value="${saleItem.flower.flowerName}" readonly>
					</div>

					<div class="form-group">
						<form:label path="quantity">Quantity</form:label>
						<form:input path="quantity" type="number" id="quantity"
							step="0.01" min="0.01" required="required" />
					</div>

					<div class="form-group">
						<label>Flower Rate</label> <input type="text"
							value="${saleItem.flowerRate}" readonly>
					</div>

					<div class="form-actions">
						<a
							href="${pageContext.request.contextPath}/view-sale-details/${saleItem.sales.salesId}"
							class="btn">Cancel</a>

						<button type="submit" class="btn btn-primary">Update Item
						</button>
					</div>

				</form:form>
			</div>
		</div>
	</div>
	<%@ include file="../common/footer.jsp"%>


</body>
</html>