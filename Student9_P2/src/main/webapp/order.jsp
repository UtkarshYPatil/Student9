<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Place Order</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<div class="page">
    <h1>Online Shopping - Place Order</h1>
    <%-- status comes from the redirect URL, so it is a parameter, not an attribute --%>
    <c:if test="${param.status == 'invalid'}">
        <p class="error">Invalid order details. Please fill all fields correctly (quantity 1-10, valid email).</p>
    </c:if>
    <form class="box" action="order" method="post">
        <label>Customer Name <input type="text" name="name"></label>
        <label>Email <input type="text" name="email"></label>
        <label>Delivery Address <input type="text" name="address"></label>
        <label>Product
            <select name="product">
                <option value="">-- Select --</option>
                <option value="Laptop">Laptop - Rs. 55000</option>
                <option value="Mobile">Mobile - Rs. 18000</option>
                <option value="Headphones">Headphones - Rs. 2000</option>
                <option value="Keyboard">Keyboard - Rs. 1200</option>
            </select>
        </label>
        <label>Quantity <input type="number" name="quantity" min="1" max="10" value="1"></label>
        <label>Delivery Option
            <select name="delivery">
                <option value="Standard">Standard (free above Rs. 1000, else Rs. 50)</option>
                <option value="Express">Express (Rs. 150)</option>
            </select>
        </label>
        <button type="submit">Place Order</button>
    </form>
</div>
</body>
</html>
