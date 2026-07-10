<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Payment</title>
</head>
<body>

<h2>Payment</h2>

<form action="payment" method="post">

Student ID<br>
<input type="number" name="studentId"><br><br>

Course ID<br>
<input type="number" name="courseId"
value="<%=request.getParameter("courseId")%>"><br><br>

Amount<br>
<input type="text" name="amount"
value="<%=request.getParameter("amount")%>"><br><br>

<input type="submit" value="Pay">

</form>

</body>
</html>