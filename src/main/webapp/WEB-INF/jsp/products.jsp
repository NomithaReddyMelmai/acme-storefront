<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Products - Acme Storefront</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/style.css">
  <link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/static/img/logo.svg">
</head>
<body>
<%@ include file="header.jsp" %>
<main>
  <h1>Products</h1>
  <table>
    <tr><th>Product</th><th>Price</th><th>Quantity</th></tr>
    <c:forEach var="product" items="${products}">
      <tr>
        <td><strong><c:out value="${product.name}"/></strong><br><c:out value="${product.description}"/></td>
        <td>$${product.price}</td>
        <td>
          <form method="post" action="${pageContext.request.contextPath}/cart">
            <input type="hidden" name="action" value="add">
            <input type="hidden" name="productId" value="${product.id}">
            <input type="number" name="quantity" value="1" min="1" max="99" aria-label="Quantity">
            <button type="submit">Add to cart</button>
          </form>
        </td>
      </tr>
    </c:forEach>
  </table>
</main>
</body>
</html>
