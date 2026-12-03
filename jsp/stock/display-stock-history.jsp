<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Stock History::</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<%@ include file="../common/header.jsp"%>
	<div class="main-container">

		<h2 class="page-title">Stock History</h2>

		<div class="content-box">


			<div class="table-container">
				<table>

					<thead>
						<tr>
							<th>Sl.No</th>
							<th>Flower Name</th>
							<th>Date</th>
							<th>Stock on Date</th>
						</tr>
					</thead>

					<tbody>
						<c:forEach var="stock" items="${stockHistory}" varStatus="status">
							<tr>
								<td>${status.count}</td>
								<td>${stock.flower.flowerName }</td>
								<td>${stock.stockDate}</td>
								<td>${stock.stockOnDate }</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</div>
		<div class="form-actions">

			<a href="${pageContext.request.contextPath}/stock" class="btn">
				Back to Stock </a>

		</div>

	</div>

	<%@ include file="../common/footer.jsp"%>

</body>
</html>