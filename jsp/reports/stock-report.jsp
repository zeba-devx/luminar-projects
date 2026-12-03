
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Stock Report::</title>

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/style.css">

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/report.css">

</head>
<body>

<%@ include file="../common/header.jsp"%>

<div class="main-container">

    <h2 class="page-title">Stock Report</h2>

    <div class="content-box">

        <c:if test="${not empty stocks}">

            <!-- Stock Summary -->
            <div class="report-summary">

                <div class="summary-card">
                    <h4>Total Flower Varieties</h4>
                    <p>${totalFlowers}</p>
                </div>

                <div class="summary-card">
                    <h4>Total Available Stock</h4>
                    <p>${totalStock}</p>
                </div>

            </div>

            <!-- Stock Details Table -->
            <div class="table-container">

                <table>

                    <thead>
                        <tr>
                            <th>Sl.No</th>
                            <th>Flower Name</th>
                            <th>Available Stock</th>
                            <th>Stock Status</th>
                        </tr>
                    </thead>

                    <tbody>

                        <c:forEach var="stock" items="${stocks}"
                            varStatus="status">

                            <tr>
                                <td>${status.count}</td>

                                <td>${stock.flower.flowerName}</td>

                                <td>${stock.stockQty}</td>

                                <td>
                                    <c:choose>

                                        <c:when test="${stock.stockQty == 0}">
                                            <span class="status-unpaid">
                                                Out of Stock
                                            </span>
                                        </c:when>

                                        <c:when test="${stock.stockQty <= 10}">
                                            <span class="status-unpaid">
                                                Low Stock
                                            </span>
                                        </c:when>

                                        <c:otherwise>
                                            <span class="status-paid">
                                                Available
                                            </span>
                                        </c:otherwise>

                                    </c:choose>
                                </td>
                            </tr>

                        </c:forEach>

                    </tbody>

                </table>

            </div>

        </c:if>

        <c:if test="${empty stocks}">
            <div class="no-record">
                No stock records found.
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
