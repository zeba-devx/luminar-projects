<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Flower::</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<%@ include file="../common/header.jsp" %>
	<div class="main-container">

		<h2 class="page-title">Flowers</h2>

		<div class="content-box">

			<div class="page-actions">
				<a href="${pageContext.request.contextPath}/add-flower"
					class="btn btn-primary">ADD FLOWER</a>
			</div>
		<div class="table-container">
			<table>

				<thead>
					<tr>
						<th>Sl.No</th>
						<th>Flower Name</th>
						<th>Active</th>
						<th>Action</th>
					</tr>
				</thead>

				<tbody>
					<c:forEach var="flower" items="${flowers}" varStatus="status">
						<tr>
							<td>${status.count}</td>
							<td>${flower.flowerName }</td>
							<td>${flower.active}</td>
							<td>
								<c:choose>	
									<c:when test="${flower.active }">
										<a href="${pageContext.request.contextPath}/edit-flower/${flower.flowerId}"
										class="btn btn-edit"> Edit Flower </a> 
										<a href="${pageContext.request.contextPath}/delete-flower/${flower.flowerId}"
										class="btn btn-delete"
										onclick="return confirm('Are you sure you want to delete this flower and its rate history?');">
											Delete Flower </a>
									</c:when>
									<c:otherwise>
										<a href="${pageContext.request.contextPath}/activate-flower/${flower.flowerId}">Activate </a>
									</c:otherwise>
								</c:choose>
							</td>
						</tr>

					</c:forEach>
					<c:if test="${empty flowers}">
						<tr>
							<td colspan="3" style="text-align: center;">No flowers available</td>
						</tr>
					</c:if>
				</tbody>

			</table>
			</div>
		</div>
		<div class="form-actions">

            <a href="${pageContext.request.contextPath}/flower"
               class="btn">
                Back to Flower List
            </a>

        </div>

	</div>

	<%@ include file="../common/footer.jsp" %>
</body>
</html>