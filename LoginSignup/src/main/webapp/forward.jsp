<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%request.setAttribute("age",16); %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<jsp:forward  page="landingPage.jsp">
<jsp:param value ="Mohammed" name="firstname"!>
<jsp:param value="anas" name ="lastname"!>
</jsp:forward>

</body>
</html>