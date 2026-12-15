<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Cart - Acme Storefront</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/style.css">
  <link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/static/img/logo.svg">
</head>
<body>
<%@ include file="header.jsp" %>
<main>
  <h1>Your cart</h1>
  <c:if test="${not empty error}"><p class="error"><c:out value="${error}"/></p></c:if>
  <c:choose>
    <c:when test="${empty sessionScope.cart.items}"><p>Your cart is empty.</p></c:when>
    <c:otherwise>
      <table>
        <tr><th>Product</th><th>Quantity</th><th>Total</th><th></th></tr>
        <c:forEach var="item" items="${sessionScope.cart.items}">
          <tr>
            <td><c:out value="${item.product.name}"/></td>
            <td>${item.quantity}</td>
            <td>$${item.lineTotal}</td>
            <td>
              <form method="post" action="${pageContext.request.contextPath}/cart">
                <input type="hidden" name="action" value="remove">
                <input type="hidden" name="productId" value="${item.product.id}">
                <button type="submit">Remove</button>
              </form>
            </td>
          </tr>
        </c:forEach>
        <tr><th colspan="2">Subtotal</th><td colspan="2">$${sessionScope.cart.subtotal}</td></tr>
        <tr><th colspan="2">Tax</th><td colspan="2">$${tax}</td></tr>
        <tr><th colspan="2">Total</th><td colspan="2"><strong>$${total}</strong></td></tr>
      </table>
      <form id="checkout" method="post" action="${pageContext.request.contextPath}/cart">
        <input type="hidden" name="action" value="checkout">
        <p>
          <label>Your name <input type="text" name="customer" maxlength="100" required></label>
          <button type="submit">Place order</button>
        </p>
      </form>
      <script src="${pageContext.request.contextPath}/static/js/cart.js"></script>
    </c:otherwise>
  </c:choose>
</main>
</body>
</html>
