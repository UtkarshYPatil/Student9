package com.lifecycle;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/lifecycle")
public class LifeCycleServlet extends HttpServlet {

    // init(): called ONCE by the container, when the servlet is loaded (first request)
    @Override
    public void init() throws ServletException {
        System.out.println("[LifeCycleServlet] init() called - servlet created");
    }

    // service(): called for EVERY request; HttpServlet.service() then calls doGet()/doPost()
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("[LifeCycleServlet] service() called - method " + request.getMethod());
        super.service(request, response);
    }

    // the form uses method="get", so the values arrive in the URL query string
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("name");
        String rollNo = request.getParameter("rollNo");
        String course = request.getParameter("course");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><head><title>Student Details</title></head><body>");
        out.println("<h2>Student Details Received</h2>");
        out.println("<p>Name: " + escape(name) + "</p>");
        out.println("<p>Roll No: " + escape(rollNo) + "</p>");
        out.println("<p>Course: " + escape(course) + "</p>");
        out.println("<p>Query string: " + escape(request.getQueryString()) + "</p>");
        out.println("<a href='index.html'>Back</a>");
        out.println("</body></html>");
    }

    // destroy(): called ONCE, when the app is stopped/undeployed
    @Override
    public void destroy() {
        System.out.println("[LifeCycleServlet] destroy() called - servlet removed");
    }

    // stops HTML typed in the form from running in the page
    private String escape(String s) {
        if (s == null || s.isBlank()) return "(not given)";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
