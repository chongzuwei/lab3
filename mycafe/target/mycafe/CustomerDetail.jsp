<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" import="java.util.List"%>
<!DOCTYPE html>
<html>

<!-- Write your name and matric number here 
 Chong Zu Wei A23CS0068
-->

<meta charset="ISO-8859-1">
<head>
    <title>Customer Info</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
    <style>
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
    <div class="container-fluid">
        <%
            String fullnameValue = (String) request.getAttribute("fullname");
            String ageValue = (String) request.getAttribute("age");
            String addressValue = (String) request.getAttribute("address");
            String membershipValue = (String) request.getAttribute("membership");
            List<String> errors = (List<String>) request.getAttribute("errors");
        %>
        <h3>MyCafe </h3>
        <% if (errors != null && !errors.isEmpty()) { %>
            <div class="alert alert-danger" role="alert">
                <ul class="mb-0">
                    <% for (String error : errors) { %>
                        <li><%= error %></li>
                    <% } %>
                </ul>
            </div>
        <% } %>

        <form method="post" action="customer-detail">
            <div class="col-lg-4">
                <h4>Customer Detail</h4>
                <div class="form-group">
                    <label for="fullname">Fullname :</label>
                    <input class="form-control" id="fullname" type="text" name="fullname"
                        placeholder="mandatory. 10 - 30 characters long" required minlength="10" maxlength="30"
                        value="<%= fullnameValue != null ? fullnameValue : "" %>">
                    <div class="invalid-feedback">Name must be between 10 and 30 characters.</div>
                </div>
                <div class="form-group">
                    <label for="age">Your Age This Year :</label>
                    <input class="form-control" id="age" type="number" name="age"
                        placeholder="mandatory. range 1 - 100" required min="1" max="100" step="1"
                        value="<%= ageValue != null ? ageValue : "" %>">
                    <div class="invalid-feedback">Age must be an integer between 1 and 100.</div>
                </div>
                <div class="form-group">
                    <label for="address">Shipping Address :</label>
                    <textarea class="form-control" id="address" name="address"
                        placeholder="mandatory. 20 - 100 characters" rows="4" minlength="20" maxlength="100"
                        required><%= addressValue != null ? addressValue : "" %></textarea>
                    <div class="invalid-feedback">Address must be between 20 and 100 characters.</div>
                </div>

                <div class="form-group">
                    <label for="membership">Have Gold Membership ? &nbsp;&nbsp;</label>
                        <input id="membershipYes" name="membership" type="radio" value="yes" required
                            <%= "yes".equalsIgnoreCase(membershipValue != null ? membershipValue : "") ? "checked" : "" %> />Yes
                        <input id="membershipNo" name="membership" type="radio" value="no"
                            <%= "no".equalsIgnoreCase(membershipValue != null ? membershipValue : "") ? "checked" : "" %> />No
                    <div class="invalid-feedback d-block">Please select a membership option.</div>
                </div>


                <input class="btn " type="submit" value="Proceed">
                <input class="btn " type="reset" value="Reset">

            </div>
        </form>
    </div>
</body>

</html>