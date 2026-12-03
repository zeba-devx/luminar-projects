<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Flower Details::</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<%@ include file="../common/header.jsp" %>
	<div class="main-container">

    <h2 class="page-title">Flower Details</h2>

    <div class="content-box">

        <!-- Flower Information -->

        <div class="details-section">

            <h3>Flower Information</h3>

            <div class="details-container">

                <div class="details-label">Flower ID</div>
                <div class="details-value">${flower.flowerId}</div>
	
				<div class="details-label">Flower Name</div>
                <div class="details-value">${flower.flowerName}</div>

            </div>
			
           </div>
           
            <hr>

        <!-- Rate History -->

        <div class="rate-history-section">

            <div class="section-header">

                <h3>Rate History</h3>


            </div>
			<div class="table-container">
            <table>

                <thead>
                    <tr>
                        <th>Sl.No</th>
                        <th>Date</th>
                        <th>Rate (₹)</th>
                    </tr>
                </thead>

                <tbody>

						<c:forEach var="history" items="${flowerRate}" varStatus="status">

							<tr>

								<td>${status.count}</td>

								<td>${history.rateDate}</td>

								<td>₹ ${history.flowerRate}</td>

							</tr>

						</c:forEach>

						<c:if test="${empty flowerRate}">
                        <tr>
                            <td colspan="3" style="text-align:center;">
                                No rate history available.
                            </td>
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

</div>
           
<%@ include file="../common/footer.jsp" %>
</body>
</html>