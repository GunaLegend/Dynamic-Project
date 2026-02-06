<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body bgcolor="white">
Your fname is <%= request.getParameter("firstname") %>
Your lname is<%= request.getParameter("lastname") %>
Your age is<%= request.getAttribute("age") %>
<%= new java.util.Date() %>
</body>
</html>