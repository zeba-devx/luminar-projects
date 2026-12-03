
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Make Payment::</title>

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/style.css">

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/payment.css">
<script src="${pageContext.request.contextPath}/js/payment-validation.js"></script>
    
</head>

<body>

<%@ include file="../common/header.jsp"%>

<div class="main-container">

    <h2 class="page-title">Make Payment</h2>

    <div class="content-box">

        <div class="payment-details">

            <h3>Bill Information</h3>

            <div class="details-container">
                <div class="details-label">Bill No</div>
                <div class="details-value">${sale.billNo}</div>
            </div>

            <div class="details-container">
                <div class="details-label">Customer Name</div>
                <div class="details-value">${sale.customer.custName}</div>
            </div>

            <div class="details-container">
                <div class="details-label">Bill Date</div>
                <div class="details-value">${sale.salesDate}</div>
            </div>

            <div class="details-container">
                <div class="details-label">Total Amount</div>
                <div class="details-value">${sale.totalAmount}</div>
            </div>

        </div>

        <div class="payment-form-section">

            <h3>Payment Information</h3>

            <form:form action="${pageContext.request.contextPath}/save-payment"
                method="post" modelAttribute="payment"
                onsubmit="return validatePaymentForm()">

                <form:hidden path="sales.salesId"
                    value="${sale.salesId}"/>


                <div class="form-group">
                    <label>Payment Mode</label>

                    <form:select path="paymentMode"
                        id="paymentMode"
                        required="required">

                        <form:option value=""
                            label="-- Select Payment Mode --"/>

                        <form:option value="Cash" label="Cash"/>
                        <form:option value="UPI" label="UPI"/>
                        <form:option value="Bank Transfer"
                            label="Bank Transfer"/>

                    </form:select>
                </div>

                <div class="form-group">
                    <label>Amount to Pay</label>

                    <input type="text"
                        value="${sale.totalAmount}"
                        readonly="readonly"/>
                </div>

                <div class="form-actions">

                    <button type="submit" class="btn btn-save">
                        Confirm Payment
                    </button>

                    <a href="${pageContext.request.contextPath}/payments"
                        class="btn btn-cancel">
                        Cancel
                    </a>

                </div>

            </form:form>

        </div>

    </div>

</div>

<%@ include file="../common/footer.jsp"%>


</body>
</html>
