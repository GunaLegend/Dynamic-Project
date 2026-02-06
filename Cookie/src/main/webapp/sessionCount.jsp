<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    
    <%
    Object o = session.getAttribute("count");
    Integer intObj;
    if (o ==null){
    	 intObj = 0; 
    }
    intObj = (Integer) o;
    int visit = intObj.intValue()+1; 
    session.setAttribute("count", intObj++);
    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
Visits: <%= session.getAttribute("count") %>
<br>
<a href = sessionCount > Try again </a>
<%= intObj %>
</body>
</html>