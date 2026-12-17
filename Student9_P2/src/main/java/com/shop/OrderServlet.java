package com.shop;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Map;

/*
 * getParameter() vs getAttribute():
 *   getParameter() reads what the browser sent (form fields), always a String.
 *   getAttribute() reads objects the server stored with setAttribute(), e.g. the totals below.
 *
 * forward() vs sendRedirect():
 *   forward()      - happens inside the server, same request, URL stays /order, attributes are kept.
 *   sendRedirect() - tells the browser to make a NEW request to another URL, attributes are lost,
 *                    so the status is passed in the URL (?status=...).
 */
@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    private static final Map<String, Integer> PRICES = Map.of(
            "Laptop", 55000,
            "Mobile", 18000,
            "Headphones", 2000,
            "Keyboard", 1200);

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String address = request.getParameter("address");
        String product = request.getParameter("product");
        String delivery = request.getParameter("delivery");
        int quantity;
        try {
            quantity = Integer.parseInt(request.getParameter("quantity"));
        } catch (NumberFormatException e) {
            quantity = 0;
        }

        boolean valid = !isEmpty(name) && !isEmpty(address)
                && email != null && email.matches("[^@\\s]+@[^@\\s]+\\.[a-zA-Z]{2,}")
                && PRICES.containsKey(product)
                && quantity >= 1 && quantity <= 10
                && ("Standard".equals(delivery) || "Express".equals(delivery));

        if (!valid) {
            response.sendRedirect(request.getContextPath() + "/order.jsp?status=invalid");
            return;
        }

        int itemTotal = PRICES.get(product) * quantity;
        // 10% discount on orders of 20000 or more
        double discount = itemTotal >= 20000 ? itemTotal * 0.10 : 0;
        // standard delivery is free above 1000
        int deliveryCharge = "Express".equals(delivery) ? 150 : (itemTotal > 1000 ? 0 : 50);
        double grandTotal = itemTotal - discount + deliveryCharge;

        request.setAttribute("price", PRICES.get(product));
        request.setAttribute("quantity", quantity);
        request.setAttribute("itemTotal", itemTotal);
        request.setAttribute("discount", discount);
        request.setAttribute("deliveryCharge", deliveryCharge);
        request.setAttribute("grandTotal", grandTotal);

        request.getRequestDispatcher("/orderSummary.jsp").forward(request, response);
    }

    private boolean isEmpty(String s) {
        return s == null || s.isBlank();
    }
}
