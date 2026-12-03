<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>::edit stock::</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<script src="${pageContext.request.contextPath}/js/edit-stock-validation.js"></script>
</head>
<body>
	<%@ include file="../common/header.jsp"%>
	<div class="main-container">

		<div class="content-box">

			<h2>Edit Stocks</h2>

			<div class="form-container">

				<form:form action="${pageContext.request.contextPath}/update-stock"
                method="post" modelAttribute="stock" onsubmit="return validateStockEditForm()">

                <form:hidden path="stockId"/>

                <div class="form-group">
                    <label>Flower Name</label>
                    <input type="text"
                        value="${stock.flower.flowerName}"
                        readonly>
                </div>

                <div class="form-group">
                    <form:label path="stockQty">
                        Available Stock (kg)
                    </form:label>

                    <form:input path="stockQty"
                        type="number"
                        id="stockQty"
                        step="0.01"
                        min="0"
                        required="required"/>
                </div>

                <div class="form-actions">
                    <a href="${pageContext.request.contextPath}/stock"
                        class="btn">Cancel</a>

                    <button type="submit" class="btn btn-primary">
                        Update Stock
                    </button>
                </div>

            </form:form>
			</div>
		</div>
	</div>
	<%@ include file="../common/footer.jsp"%>

</body>
</html>