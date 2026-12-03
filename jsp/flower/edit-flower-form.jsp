<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::edit flower::</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<script src="${pageContext.request.contextPath}/js/flower-validation.js"></script>
</head>
<body>
	<%@ include file="../common/header.jsp" %>
	<div class="main-container">

    <h2 class="page-title">Edit Flower</h2>

    <div class="content-box">

        <div class="form-container">

            <form:form action="${pageContext.request.contextPath}/update-flower"
                       method="post"
                       modelAttribute="flower"
                       onsubmit="return validateFlowerForm()">

                <!-- Hidden Flower ID -->
                <form:hidden path="flowerId"/>

                <div class="form-group">

                    <form:label path="flowerName">Flower Name</form:label>

                    <form:input path="flowerName"
                                placeholder="Enter flower name"
                                id="flowerName"
                                required="required"/>

                </div>

                <div class="form-actions">

                    <a href="${pageContext.request.contextPath}/view-details/${flower.flowerId}"
                       class="btn">
                        Cancel
                    </a>

                    <button type="submit" class="btn btn-primary">
                        Update Flower
                    </button>

                </div>

            </form:form>

        </div>

    </div>

</div>
<%@ include file="../common/footer.jsp" %>
</body>
</html>