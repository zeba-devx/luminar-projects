<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Stock::</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<%@ include file="../common/header.jsp"%>
	<div class="main-container">

		<h2 class="page-title">Stock Management</h2>
		<div class="content-box">

			<div class="page-actions">
				<a href="${pageContext.request.contextPath}/add-stock"
					class="btn btn-primary">ADD STOCK</a>
			</div>
			<div class="table-container">
				<table>

					<thead>
						<tr>
							<th>Sl.No</th>
							<th>Flower Name</th>
							<th>Available Stock</th>
							<th>Action</th>
						</tr>
					</thead>

					<tbody>
						<c:forEach var="stock" items="${stocks}" varStatus="status">
							<tr>
								<td>${status.count}</td>
								<td>${stock.flower.flowerName }</td>
								<td>${stock.stockQty}</td>
								<td><a href="${pageContext.request.contextPath}/edit-stock/${stock.flower.flowerId}"
									class="btn btn-primary"> Edit Stock </a>
									<a href="${pageContext.request.contextPath}/view-history/${stock.flower.flowerId}"
									class="btn btn-primary"> View history </a></td>
							</tr>

						</c:forEach>
						<c:if test="${empty stocks}">
							<tr>
								<td colspan="4" style="text-align: center;">No history of
									stocks.</td>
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