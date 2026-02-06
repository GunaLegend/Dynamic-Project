<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    
  <%
  String v1 = request.getParameter("name");
  if(v1==null || v1.trim().length()==1){
	  
  
  %>  
  
  <jsp:forward page="stateless.jsp"/>
  
  <% 
  }
  Cookie ck = new Cookie("Name",v1);
  response.addCookie(ck);
  %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>
You name 
<a href="getCookie.jsp" >jk</h1>
</body>
</html>