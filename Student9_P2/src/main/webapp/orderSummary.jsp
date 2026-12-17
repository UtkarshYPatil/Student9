<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Order Summary</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<div class="page">
    <h1>Order Summary</h1>
    <div class="box">
        <%-- param.* = values typed in the form, the rest = attributes set by OrderServlet --%>
        <table>
            <tr><th>Customer</th><td><c:out value="${param.name}"/></td></tr>
            <tr><th>Email</th><td><c:out value="${param.email}"/></td></tr>
            <tr><th>Address</th><td><c:out value="${param.address}"/></td></tr>
            <tr><th>Product</th><td><c:out value="${param.product}"/> @ Rs. ${price}</td></tr>
            <tr><th>Quantity</th><td>${quantity}</td></tr>
            <tr><th>Item Total</th><td>Rs. ${itemTotal}</td></tr>
            <tr><th>Discount</th><td>- Rs. ${discount}</td></tr>
            <tr><th>Delivery (<c:out value="${param.delivery}"/>)</th><td>Rs. ${deliveryCharge}</td></tr>
            <tr><th>Grand Total</th><td><b>Rs. ${grandTotal}</b></td></tr>
        </table>
        <p class="success">Order placed successfully!</p>
    </div>
    <a class="button" href="order.jsp">New Order</a>
</div>
</body>
</html>
