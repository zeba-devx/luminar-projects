<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Payment Report::</title>

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/style.css">

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/report.css">

</head>
<body>

<%@ include file="../common/header.jsp"%>

<div class="main-container">

    <h2 class="page-title">Payment Report</h2>

    <div class="content-box">

        <!-- Payment Summary -->
        <c:if test="${not empty payments}">

            <div class="report-summary">

                <div class="summary-card">
                    <h4>Total Payments</h4>
                    <p>${totalPayments}</p>
                </div>

                <div class="summary-card">
                    <h4>Total Amount Collected</h4>
                    <p>₹ ${totalAmount}</p>
                </div>

            </div>

            <!-- Payment Details Table -->
            <div class="table-container">

                <table>

                    <thead>
                        <tr>
                            <th>Sl.No</th>
                            <th>Bill No</th>
                            <th>Customer Name</th>
                            <th>Payment Date</th>
                            <th>Payment Mode</th>
                            <th>Amount</th>
                        </tr>
                    </thead>

                    <tbody>

                        <c:forEach var="payment" items="${payments}"
                            varStatus="status">

                            <tr>
                                <td>${status.count}</td>

                                <td>${payment.sales.billNo}</td>

                                <td>${payment.sales.customer.custName}</td>

                                <td>${payment.paymentDate}</td>

                                <td>${payment.paymentMode}</td>

                                <td>₹ ${payment.sales.totalAmount}</td>
                            </tr>

                        </c:forEach>

                    </tbody>

                </table>

            </div>

        </c:if>

        <!-- No Payment Records -->
        <c:if test="${empty payments}">

            <div class="no-record">
                No payment records found.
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
