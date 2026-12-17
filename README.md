# Student 9 - FSD-II Practical Exam

## Program 1 (E05): Servlet Life Cycle and Request Parameter Demonstration

Folder: `Student9_P1`

Create a servlet that demonstrates init(), service() and destroy() through clear log messages. Provide an HTML form that submits a student's name, roll number and course using GET. Read the submitted values with getParameter() and display them in an HTML response. Explain when the container invokes each life-cycle method and how request parameters are received.

Web app: open the folder in IntelliJ as a Maven project and deploy it to Tomcat 10/11 (e.g. SmartTomcat).

## Program 2 (H05): Online Shopping Order Workflow Using RequestDispatcher and Redirect

Folder: `Student9_P2`

Develop an online shopping order application using JSP/HTML and servlets. The order form must collect customer details, product, quantity and delivery option. An OrderServlet validates the input, calculates item total, discount and delivery charge, then places the calculated values in request attributes and forwards to an OrderSummary JSP using RequestDispatcher.forward(). For invalid input, use sendRedirect() to return to the order form with an appropriate status indicator. Demonstrate and explain getParameter() versus getAttribute(), forward versus redirect, and the difference in request handling.

Web app: open the folder in IntelliJ as a Maven project and deploy it to Tomcat 10/11 (e.g. SmartTomcat).
