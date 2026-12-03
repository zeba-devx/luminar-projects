<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<%@ include file="../common/header.jsp"%>
	<div class="main-container">

		<h2 class="page-title">Flower Management</h2>

		<div class="content-box">

			<div class="report-action">

				<a href="${pageContext.request.contextPath}/sales-report"
					class="btn btn-primary">SALES REPORT</a> <a
					href="${pageContext.request.contextPath}/payment-report"
					class="btn btn-primary">PAYMENT REPORT</a> <a
					href="${pageContext.request.contextPath}/stock-report"
					class="btn btn-primary">STOCK REPORT</a> <a
					href="${pageContext.request.contextPath}/flower-rate-report"
					class="btn btn-primary">FLOWER RATE REPORT</a>

			</div>
		</div>
	</div>
	<%@ include file="../common/footer.jsp"%>

</body>
</html>