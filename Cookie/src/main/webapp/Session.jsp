<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <!--  HTTP Session  is a state lesss protocal -->
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1> is NEw : = <%= session.isNew() %>
<br>


Session ID: =
<%= session.getId()%>

<br>
Session active time := <%= session.getMaxInactiveInterval() %>
<a href="Session.jsp">Visit Again</a>
 </h1>
</body>
</html>