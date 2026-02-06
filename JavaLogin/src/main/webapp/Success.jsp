<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
You Have Logged in success.
<br>
<%= request.getAttribute("UserName") %>
<br>
<%= request.getAttribute("UserPassword") %>

</body>
</html>