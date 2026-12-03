<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Sales Items::</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
<script
	src="${pageContext.request.contextPath}/js/sale-item-validation.js"></script>
</head>
<body>
	<%@ include file="../common/header.jsp"%>
	<div class="main-container">

		<h2 class="page-title">Sales Items</h2>

		<div class="content-box">

			<div class="details-section">

				<h3>Sales Information</h3>

				<div class="details-container">

					<div class="details-label">Bill No</div>
					<div class="details-value">
						<c:if test="${not empty sales}">
        					${sales[0].sales.billNo}
   						 </c:if>
					</div>
				</div>

			</div>

			<div class="table-container">
				<table>

					<thead>
						<tr>
							<th>Sl.No</th>
							<th>Flower Name</th>
							<th>Quantity</th>
							<th>Rate</th>
							<th>Action</th>
						</tr>
					</thead>

					<tbody>
						<c:forEach var="sale" items="${sales}" varStatus="status">
							<tr>
								<td>${status.count}</td>
								<td>${sale.flower.flowerName }</td>
								<td>${sale.quantity}</td>
								<td>${sale.flowerRate }</td>
								<td>
									<c:set var="paid" value="false" /> 
									<c:forEach var="payment" items="${payments}">
										<c:if test="${payment.sales.salesId == sale.sales.salesId}">
											<c:set var="paid" value="true" />
										</c:if>
									</c:forEach> <c:choose>
										<c:when test="${paid}">
											<span class="completed-text">Paid</span>
										</c:when>
										<c:otherwise>
											<a
												href="${pageContext.request.contextPath}/edit-sale-item/${sale.salesItemId}">
												Edit </a>

											<a
												href="${pageContext.request.contextPath}/delete-sale-item/${sale.salesItemId}"
												onclick="return confirm('Are you sure you want to delete this item?')">
												Delete </a>
										</c:otherwise>
									</c:choose></td>
							</tr>

						</c:forEach>
						<c:if test="${empty sales}">
							<tr>
								<td colspan="5" style="text-align: center;">No Sales
									Record.</td>
							</tr>
						</c:if>
					</tbody>

				</table>
			</div>
		</div>
		<div class="form-actions">

			<a href="${pageContext.request.contextPath}/sales" class="btn">
				Back to Sales </a>

		</div>

	</div>
	<%@ include file="../common/footer.jsp"%>

</body>
</html>