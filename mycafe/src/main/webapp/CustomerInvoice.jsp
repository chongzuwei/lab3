<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" import="com.mycafe.model.Customer,com.mycafe.model.OrderItem,com.mycafe.model.OrderSummary"%>
<!DOCTYPE html>
<html>
<!-- Write your name and matric number here 
 Chong Zu Wei A23CS0068
-->
<head>
    <meta charset="ISO-8859-1">
    <title>Customer Invoice</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
    <style>
        .invoice-header {
            margin-top: 20px;
            margin-bottom: 20px;
        }
        .btn{
            transition: all .5s ease;
            width: 30%;
            border-radius: 30px;
            color:#008080;
            font-weight: 600;
            background-color: #fff;
            border: 1px solid #008080;
            margin-top: 1.5em;
            margin-bottom: 1em;
        }
        .btn:hover, .btn:focus{
            background-color: #008080;
            color:#fff;
        }
    </style>
</head>
<body>
<%
    Customer customer = (Customer) session.getAttribute("customer");
    OrderSummary summary = (OrderSummary) session.getAttribute("orderSummary");
    String paymentMethod = (String) session.getAttribute("paymentMethod");
%>
<div class="container">
    <div class="invoice-header text-center">
        <h2>MyCafe</h2>
        <h4>Customer Invoice</h4>
    </div>
            <p><strong>Customer Name:</strong><br> <%= customer.getFullName() %></p>
            <p><strong>Amount paid:$</strong><br> <%= String.format("%.2f", summary.getGrandTotal()) %></p>
            <p><strong>Payment Method:</strong><br> <%= paymentMethod.substring(0,1).toUpperCase() + paymentMethod.substring(1) %></p>
            <p><strong>Shipping Address:</strong><br> <%= customer.getShippingAddress() %></p>
</body>
</html>

