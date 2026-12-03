
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Payment Details::</title>

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/style.css">

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/payment.css">
</head>

<body>

<%@ include file="../common/header.jsp"%>

<div class="main-container">

    <h2 class="page-title">Payment Details</h2>

    <div class="content-box">

        <div class="table-container">

            <table>
                <thead>
                    <tr>
                        <th>Sl.No</th>
                        <th>Bill No</th>
                        <th>Customer Name</th>
                        <th>Bill Date</th>
                        <th>Total Amount</th>
                        <th>Payment Status</th>
                        <th>Action</th>
                    </tr>
                </thead>

                <tbody>

                    <c:forEach var="sale" items="${sales}"
                        varStatus="status">

                        <tr>
                            <td>${status.count}</td>
                            <td>${sale.billNo}</td>
                            <td>${sale.customer.custName}</td>
                            <td>${sale.salesDate}</td>
                            <td>${sale.totalAmount}</td>

                            <td>
                                <c:set var="paid" value="false"/>

                                <c:forEach var="payment"
                                    items="${payments}">

                                    <c:if test="${payment.sales.salesId == sale.salesId}">
                                        <c:set var="paid" value="true"/>
                                    </c:if>

                                </c:forEach>

                                <c:choose>
                                    <c:when test="${paid}">
                                        <span class="status-paid">Paid</span>
                                    </c:when>

                                    <c:otherwise>
                                        <span class="status-unpaid">Unpaid</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>

                            <td>
                                <c:if test="${not paid}">
                                    <a href="${pageContext.request.contextPath}/make-payment/${sale.salesId}"
                                        class="btn btn-edit">
                                        Make Payment
                                    </a>
                                </c:if>

                                <c:if test="${paid}">
                                    <span class="completed-text">Completed</span>
                                </c:if>
                            </td>

                        </tr>

                    </c:forEach>

                    <c:if test="${empty sales}">
                        <tr>
                            <td colspan="7" class="no-record">
                                No Sales Records Found.
                            </td>
                        </tr>
                    </c:if>

                </tbody>
            </table>

        </div>

    </div>

</div>

<%@ include file="../common/footer.jsp"%>

</body>
</html>
