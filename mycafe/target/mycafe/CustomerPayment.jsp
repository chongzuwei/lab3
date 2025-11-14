<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" import="com.mycafe.model.Customer,com.mycafe.model.OrderItem,com.mycafe.model.OrderSummary,java.util.List"%>
<!DOCTYPE html>
<html>
<!-- Write your name and matric number here 
 Chong Zu Wei A23CS0068
-->

<head>
<meta charset="ISO-8859-1">
    <title>Cust Payment</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
    <style>

		.tbl{
			width: 100%;
			color:#f8f9fa;
			font-weight: 600;
			background-color: #505050;
			border: 1px solid #008080;
			margin-top: 1.5em;
			margin-bottom: 1em;
		}

        .btn{
            transition: all .5s ease;
            width: 50%;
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
    <div class="container-fluid">
        <%
            Customer customer = (Customer) session.getAttribute("customer");
            OrderSummary summary = (OrderSummary) session.getAttribute("orderSummary");
            List<String> errors = (List<String>) request.getAttribute("errors");
            String selectedPayment = (String) request.getAttribute("selectedPayment");
            if (selectedPayment == null) {
                selectedPayment = (String) session.getAttribute("paymentMethod");
            }
        %>
        <h3>MyCafe</h3>
        <h5>Payment</h5>

        <% if (customer == null || summary == null) { %>
            <div class="alert alert-warning" role="alert">
                Your order session has expired. Please <a href="CustomerDetail.jsp" class="alert-link">start again</a>.
            </div>
        <% } else { %>
            <% if (errors != null && !errors.isEmpty()) { %>
                <div class="alert alert-danger" role="alert">
                    <ul class="mb-0">
                        <% for (String error : errors) { %>
                            <li><%= error %></li>
                        <% } %>
                    </ul>
                </div>
            <% } %>

         
                <div class="col-lg-6">
                    <h4>Order Summary</h4>
                      <p><strong>Name:</strong> <%= customer.getFullName() %></p>
                    <table class="table table-striped table-bordered tbl">
                        <thead class="thead-dark">
                            <tr>
                                <th>Set</th>
                                <th>Drink</th>
                                <th class="text-right">Quantity</th>
                                <th class="text-right">Unit Price</th>
                                <th class="text-right">Line Total</th>
                            </tr>
                        </thead>
                        <tbody>
                        <% if (summary.getItems().isEmpty()) { %>
                            <tr>
                                <td colspan="5" class="text-center">No items selected</td>
                            </tr>
                        <% } else { %>
                            <% for (OrderItem item : summary.getItems()) { %>
                                <tr>
                                    <td><%= item.getSetName() %></td>
                                    <td><%= item.getDrink() %></td>
                                    <td class="text-right"><%= item.getQuantity() %></td>
                                    <td class="text-right">$<%= String.format("%.2f", item.getUnitPrice()) %></td>
                                    <td class="text-right">$<%= String.format("%.2f", item.getLineTotal()) %></td>
                                </tr>
                            <% } %>
                        <% } %>
                        </tbody>
                    </table>
                    <div>
                        <p><strong>Total amount:</strong> $<%= String.format("%.2f", summary.getSubtotal()) %></p>
                        <p><strong>Senior Discount (5%):</strong> $<%= String.format("%.2f", summary.getSeniorDiscountAmount()) %></p>
                        <p><strong>Gold Membership Discount (10%):</strong> $<%= String.format("%.2f", summary.getMembershipDiscountAmount()) %></p>
                        <p><strong>Total Discount:</strong> $<%= String.format("%.2f", summary.getTotalDiscount()) %></p>
                        <p><strong>Amount Payable:</strong> $<%= String.format("%.2f", summary.getGrandTotal()) %></p>
                    </div>
                </div>
            </div>

            <form method="post" action="customer-payment">
                <div class="col-lg-5 px-0">
                    <div class="form-group">
                        <label for="payment">Payment Method :</label>
                        <select class="form-control" required name="payment" id="payment">
                            <option value="" disabled <%= selectedPayment == null ? "selected" : "" %>>Select your payment method...</option>
                            <option value="online banking" <%= "online banking".equalsIgnoreCase(selectedPayment) ? "selected" : "" %>>Online Banking</option>
                            <option value="card" <%= "card".equalsIgnoreCase(selectedPayment) ? "selected" : "" %>>Credit/Debit Card</option>
                            <option value="e-wallet" <%= "e-wallet".equalsIgnoreCase(selectedPayment) ? "selected" : "" %>>E-Wallet</option>
                        </select>
                    </div>
                </div>
                <input class="btn" type="submit" value="Confirm Payment" name="orderBtn" />
            </form>
        <% } %>
    </div>
</body>

</html>