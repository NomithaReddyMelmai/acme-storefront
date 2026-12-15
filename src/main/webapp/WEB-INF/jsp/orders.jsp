<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Orders - Acme Storefront</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/style.css">
  <link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/static/img/logo.svg">
</head>
<body>
<%@ include file="header.jsp" %>
<main>
  <h1>Orders</h1>
  <c:choose>
    <c:when test="${empty orders}"><p>No orders yet.</p></c:when>
    <c:otherwise>
      <table>
        <tr><th>Order</th><th>Customer</th><th>Subtotal</th><th>Placed</th><th>Invoice</th></tr>
        <c:forEach var="order" items="${orders}">
          <tr>
            <td>#${order.id}</td>
            <td><c:out value="${order.customer}"/></td>
            <td>$${order.subtotal}</td>
            <td><fmt:formatDate value="${order.createdAt}" pattern="yyyy-MM-dd HH:mm"/></td>
            <td><a href="http://localhost:8182/billing/invoice?id=${order.invoiceId}">#${order.invoiceId}</a> ${order.invoiceStatus}</td>
          </tr>
        </c:forEach>
      </table>
    </c:otherwise>
  </c:choose>
</main>
</body>
</html>
