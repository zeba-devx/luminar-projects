<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Dashboard::</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/dashboard.css">
</head>

<body>

	<%@ include file="../common/header.jsp"%>

	<div class="main-container">

		<div class="dashboard-heading">
			<div>
				<h2 class="page-title">Dashboard</h2>
				<p>Welcome to Flower Management System</p>
			</div>
		</div>

		<div class="dashboard-grid">

			<div class="dashboard-card">
				<h3>Flower Management</h3>
				<p>Manage flower details, add new flowers and update existing
					records.</p>
				<a href="${pageContext.request.contextPath}/flower"
					class="dashboard-btn">Manage Flowers</a>
			</div>

			<div class="dashboard-card">
				<h3>Stock Management</h3>
				<p>View available stock and manage stock entries.</p>
				<a href="${pageContext.request.contextPath}/stock"
					class="dashboard-btn">Manage Stock</a>
			</div>

			<div class="dashboard-card">
				<h3>Customer Management</h3>
				<p>Add new customers, view customer details and manage customer
					records.</p>
				<a href="${pageContext.request.contextPath}/customers"
					class="dashboard-btn">Manage Customers</a>
			</div>

			<div class="dashboard-card">
				<h3>Billing</h3>
				<p>Create customer bills and manage sales details.</p>
				<a href="${pageContext.request.contextPath}/sales"
					class="dashboard-btn">Manage Billing</a>
			</div>

			<div class="dashboard-card">
				<h3>Payments</h3>
				<p>View payment status and record payments for bills.</p>
				<a href="${pageContext.request.contextPath}/payments"
					class="dashboard-btn">Manage Payments</a>
			</div>

			<div class="dashboard-card">
				<h3>Reports</h3>
				<p>View sales, payment, stock and flower rate reports.</p>
				<a href="${pageContext.request.contextPath}/reports"
					class="dashboard-btn">View Reports</a>
			</div>

			<div class="dashboard-card">
				<h3>Logout</h3>
				<p>Exit the Flower Management System securely.</p>
				<a href="${pageContext.request.contextPath}/logout"
					class="dashboard-btn logout-btn">Logout</a>
			</div>

		</div>

	</div>

	<%@ include file="../common/footer.jsp"%>

</body>
</html>
