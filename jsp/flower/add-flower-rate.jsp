<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::Add Flower Rate::</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<script src="${pageContext.request.contextPath}/js/flower-rate-validation.js"></script>
</head>
<body>
	<%@ include file="../common/header.jsp" %>
	<div class="main-container">

    <div class="content-box">

        <h2>Add Flower Rate</h2>

        <div class="form-container">

            <form:form action="${pageContext.request.contextPath}/save-flower-rate"
                       method="post"
                       modelAttribute="flowerRate" 
                       onsubmit="return validateRateForm()">

                <div class="form-group">
                    <form:label path="flower.flowerId">Select Flower</form:label>

                    <form:select path="flower.flowerId" id="flowerId" required="required">
                        <form:option value="" label="-- Select Flower --"/>

                        <form:options items="${flowers}"
                                      itemValue="flowerId"
                                      itemLabel="flowerName"/>
                    </form:select>
                </div>

                <div class="form-group">
                    <form:label path="rateDate">Rate Date</form:label>
                    <form:input path="rateDate" type="date" id="date" required="required"/>
                </div>

                <div class="form-group">
                    <form:label path="flowerRate">Flower Rate</form:label>
                    <form:input path="flowerRate"
                                type="number"
                                id="flowerRate"
                                step="0.01"
                                required="required"/>
                </div>

                <div class="form-actions">
                    <a href="${pageContext.request.contextPath}/flower"
                       class="btn">Cancel</a>

                    <button type="submit" class="btn btn-primary">
                        Save Rate
                    </button>
                </div>

            </form:form>

        </div>
    </div>
</div>
<%@ include file="../common/footer.jsp" %>
</body>
</html>