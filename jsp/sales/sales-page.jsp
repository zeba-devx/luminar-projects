<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Sales Management::</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<%@ include file="../common/header.jsp"%>
	<div class="main-container">

		<h2 class="page-title">Sales Management</h2>

		<div class="content-box">

			<div class="page-actions">
				<a href="${pageContext.request.contextPath}/add-bill"
					class="btn btn-primary">BILLING</a>
			</div>
			<div class="table-container">
				<table>

					<thead>
						<tr>
							<th>Sl.No</th>
							<th>Customer Name</th>
							<th>BillNo</th>
							<th>Sale Date</th>
							<th>Total Amount</th>
							<th>Action</th>
						</tr>
					</thead>

					<tbody>
						<c:forEach var="sales" items="${salesList}" varStatus="status">
							<tr>
								<td>${status.count}</td>
								<td>${sales.customer.custName}</td>
								<td>${sales.billNo}</td>
								<td>${sales.salesDate}</td>
								<td>${sales.totalAmount}</td>

								<td><a
									href="${pageContext.request.contextPath}/view-sale-details/${sales.salesId}"
									class="btn btn-primary"> View Details </a> 
									<c:set var="paid" value="false" /> 
									<c:forEach var="payment" items="${payments}">
										<c:if test="${payment.sales.salesId == sales.salesId}">
											<c:set var="paid" value="true" />
										</c:if>
									</c:forEach> 
									<c:choose>
										<c:when test="${paid}">
											<span class="completed-text">Paid - Cannot Delete</span>
										</c:when>

										<c:otherwise>
											<a
												href="${pageContext.request.contextPath}/delete-bill/${sales.salesId}"
												onclick="return confirm('Are you sure you want to delete this bill?')">
												Delete </a>
										</c:otherwise>
									</c:choose></td>
							</tr>
						</c:forEach>
						<c:if test="${empty salesList}">
							<tr>
								<td colspan="6" style="text-align: center;">No Sales
									Record.</td>
							</tr>
						</c:if>
					</tbody>

				</table>
			</div>
		</div>

	</div>
	<%@ include file="../common/footer.jsp"%>

</body>
</html>