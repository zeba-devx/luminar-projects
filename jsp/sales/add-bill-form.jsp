<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Add Bill::</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
<script src="${pageContext.request.contextPath}/js/billing.js"></script>
</head>
<body>
	<%@ include file="../common/header.jsp"%>
	<div class="main-container">

		<div class="content-box">

			<h2>BILLING</h2>

			<div class="form-container">
				<form id="billForm"
					action="${pageContext.request.contextPath}/save-bill" method="post"
					onsubmit="return validateBillForm()">

					<div class="form-group">
						<label for="customerId">Select Customer</label> <select
							name="customerId" id="customerId" required="required">
							<option value="">-- Select Customer --</option>
							<c:forEach var="c" items="${customers}">
								<option value="${c.custId}">
									<c:out value="${c.custName}" />
								</option>
							</c:forEach>
						</select>
					</div>

					<div class="form-group">
						<label for="salesDate">Date</label> <input type="date"
							name="salesDate" id="salesDate" value="${sales.salesDate}"
							readonly="readonly" required="required" />
					</div>

					<table class="table-container">
						<thead>
							<tr>
								<th>Select</th>
								<th>Flower</th>
								<th>Rate</th>
								<th>Available Stock</th>
								<th>Quantity</th>
								<th>Amount</th>
							</tr>
						</thead>
						<tbody>
							<c:choose>
								<c:when test="${empty flowerRates}">
									<tr>
										<td colspan="5">No flower rates available</td>
									</tr>
								</c:when>
								<c:otherwise>
									<c:forEach var="r" items="${flowerRates}">

										<c:set var="availableStock" value="0" />

										<c:forEach var="stock" items="${stocks}">
											<c:if test="${stock.flower.flowerId == r.flower.flowerId}">
												<c:set var="availableStock" value="${stock.stockQty}" />
											</c:if>
										</c:forEach>

										<tr class="bill-row" data-rate="${r.flowerRate}"
											data-stock="${availableStock}">

											<td><input type="checkbox" class="chk" /> <input
												type="hidden" name="flowerId" value="${r.flower.flowerId}"
												disabled="disabled" /></td>

											<td><c:out value="${r.flower.flowerName}" /></td>

											<td>${r.flowerRate}</td>

											<td class="available-stock">${availableStock}</td>

											<td><input type="number" name="quantity" class="qty"
												min="0.01" step="any" disabled="disabled" /> <span
												class="stock-error"></span></td>

											<td class="amt">0.00</td>

										</tr>

									</c:forEach>
								</c:otherwise>
							</c:choose>
						</tbody>
					</table>

					<div class="bill-total">
						Total: <span id="total">0.00</span>
					</div>

					<div class="form-actions">
						<a href="${pageContext.request.contextPath}/sales" class="btn">Cancel</a>
						<button type="submit" class="btn btn-primary">Save Bill</button>
					</div>

				</form>
			</div>
		</div>
	</div>
	<%@ include file="../common/footer.jsp"%>

</body>
</html>