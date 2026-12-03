<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>:: Flower Management ::</title>
 <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	 <%@ include file="../common/header.jsp" %>
	<div class="main-container">

		<h2 class="page-title">Flower Management</h2>

		<div class="content-box">

			<div class="page-actions">
				<a href="${pageContext.request.contextPath}/flower-details"
					class="btn btn-primary">FLOWER DETAILS</a>
			</div>
			<div class="page-actions">
				<a href="${pageContext.request.contextPath}/flower-rate"
					class="btn btn-primary"> ADD RATE</a>
			</div>
			<div class="table-container">
			<table>

				<thead>
					<tr>
						<th>Sl.No</th>
						<th>Flower Name</th>
						<th>Active</th>
						<th>Latest Rate</th>
						<th>Rate Date</th>
						<th>Action</th>
					</tr>
				</thead>

				<tbody>
					<c:forEach var="history" items="${flowers}" varStatus="status">
						<tr>
							<td>${status.count}</td>
							<td>${history.flower.flowerName }</td>
							<td>${history.flower.active}</td>
							<td>${history.flowerRate }</td>
							<td>${history.rateDate }</td>
							<td><a
								href="${pageContext.request.contextPath}/view-details/${history.flower.flowerId}"
								class="btn btn-primary"> View Details </a> 
								
							</td>
						</tr>

					</c:forEach>
					<c:if test="${empty flowers}">
						<tr>
							<td colspan="6" style="text-align: center;">No flowers with
								available rates found.</td>
						</tr>
					</c:if>
				</tbody>

			</table>
		</div>
		</div>

	</div>
	<%@ include file="../common/footer.jsp" %>
</body>
</html>