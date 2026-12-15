<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Acme Storefront</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/style.css">
  <link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/static/img/logo.svg">
</head>
<body>
<%@ include file="header.jsp" %>
<main>
  <h1>Welcome to Acme</h1>
  <p>Everyday things for work and travel.</p>
  <div class="cards">
    <div class="card"><strong>${productCount}</strong><a href="${pageContext.request.contextPath}/products">Products</a></div>
    <div class="card"><strong>${orderCount}</strong><a href="${pageContext.request.contextPath}/orders">Orders</a></div>
  </div>
</main>
</body>
</html>
