<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Customer Management::</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<%@ include file="../common/header.jsp"%>
	<div class="main-container">

		<h2 class="page-title">Flower Management</h2>

		<div class="content-box">

			<div class="page-actions">
				<a href="${pageContext.request.contextPath}/add-customer"
					class="btn btn-primary">ADD CUSTOMER</a>
			</div>
			<div class="table-container">
				<table>

					<thead>
						<tr>
							<th>Sl.No</th>
							<th>Customer Name</th>
							<th>Address</th>
							<th>Phone</th>
							<th>Action</th>
						</tr>
					</thead>

					<tbody>
						<c:forEach var="customer" items="${customers}" varStatus="status">
							<tr>
								<td>${status.count}</td>
								<td>${customer.custName }</td>
								<td>${customer.custAddress}</td>
								<td>${customer.custPhone }</td>
								<td><a href="${pageContext.request.contextPath}/edit-customer/${customer.custId}"
									class="btn btn-edit"> Edit </a> 
									<a href="${pageContext.request.contextPath}/delete-customer/${customer.custId}"
									class="btn btn-delete"
									onclick="return confirm('Are you sure you want to delete this flower and its rate history?');">
										Delete</a></td>
							</tr>

						</c:forEach>
						<c:if test="${empty customers}">
							<tr>
								<td colspan="5" style="text-align: center;">No Customers
									Found.</td>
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