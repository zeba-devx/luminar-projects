<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Sales Report::</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/reports.css">

</head>
<body>

	<%@ include file="../common/header.jsp"%>

	<div class="main-container">

		<h2 class="page-title">Sales Report</h2>

		<div class="content-box">

			<!-- Date Filter -->
			<form
				action="${pageContext.request.contextPath}/generate-sales-report"
				method="post" class="report-filter">

				<div class="filter-group">
					<label>From Date</label> <input type="date" name="fromDate"
						value="${fromDate}" required>
				</div>

				<div class="filter-group">
					<label>To Date</label> <input type="date" name="toDate"
						value="${toDate}" required>
				</div>

				<button type="submit" class="btn btn-save">Generate Report
				</button>

			</form>

			<!-- Sales Report Table -->
			<c:if test="${not empty sales}">

				<div class="report-summary">

					<div class="summary-card">
						<h4>Total Bills</h4>
						<p>${sales.size()}</p>
					</div>

					<div class="summary-card">
						<h4>Total Sales</h4>
						<p>₹ ${totalSales}</p>
					</div>

				</div>

				<div class="table-container">

					<table>

						<thead>
							<tr>
								<th>Sl.No</th>
								<th>Bill No</th>
								<th>Customer Name</th>
								<th>Sales Date</th>
								<th>Total Amount</th>
							</tr>
						</thead>

						<tbody>

							<c:forEach var="sale" items="${sales}" varStatus="status">

								<tr>
									<td>${status.count}</td>
									<td>${sale.billNo}</td>
									<td>${sale.customer.custName}</td>
									<td>${sale.salesDate}</td>
									<td>₹ ${sale.totalAmount}</td>
								</tr>

							</c:forEach>

						</tbody>

					</table>

				</div>

			</c:if>

			<!-- No Records -->
			<c:if test="${not empty fromDate and empty sales}">
				<div class="no-record">No sales records found for the selected
					date range.</div>
			</c:if>

		</div>
		<div class="form-actions">

			<a href="${pageContext.request.contextPath}/reports" class="btn">
				Back to Reports </a>

		</div>

	</div>

	<%@ include file="../common/footer.jsp"%>

</body>
</html>
