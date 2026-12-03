<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Flower Rate Report::</title>

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/style.css">

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/report.css">

</head>
<body>

<%@ include file="../common/header.jsp"%>

<div class="main-container">

    <h2 class="page-title">Flower Rate Report</h2>

    <div class="content-box">

        <c:if test="${not empty rates}">

            <div class="table-container">

                <table>

                    <thead>
                        <tr>
                            <th>Sl.No</th>
                            <th>Flower Name</th>
                            <th>Rate Date</th>
                            <th>Flower Rate</th>
                        </tr>
                    </thead>

                    <tbody>

                        <c:forEach var="rate" items="${rates}"
                            varStatus="status">

                            <tr>
                                <td>${status.count}</td>

                                <td>${rate.flower.flowerName}</td>

                                <td>${rate.rateDate}</td>

                                <td>₹ ${rate.flowerRate}</td>
                            </tr>

                        </c:forEach>

                    </tbody>

                </table>

            </div>

        </c:if>

        <c:if test="${empty rates}">
            <div class="no-record">
                No flower rate records found.
            </div>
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
