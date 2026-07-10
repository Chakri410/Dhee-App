<%@ page import="java.util.List"%>
<%@ page import="com.dto.Course"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Courses</title>
</head>
<body>

<h2>Available Courses</h2>

<%
List<Course> list=(List<Course>)request.getAttribute("courses");

if(list!=null){

for(Course c:list){
%>

<hr>

<h3><%=c.getTitle()%></h3>

<p><%=c.getDescription()%></p>

Price : <%=c.getPrice()%><br>

Duration : <%=c.getDuration()%><br><br>

<form action="payment.jsp">

<input type="hidden" name="courseId" value="<%=c.getCourseId()%>">

<input type="hidden" name="amount" value="<%=c.getPrice()%>">

<input type="submit" value="Buy Now">

</form>

<%
}
}
%>

</body>
</html>