<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%
    String nameValue =null;
   Cookie c[]= request.getCookies();
   if(c!=null && c.length>0){
	   for(int i=0; i<c.length; i++){
		   {
			   if(c[i].getName().equals("Name")){
				   nameValue= c[i].getValue();
				   break;
			   }
		   }
	   }
   }
   
   %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body bgcolor="green" text="white">
<h1>
The name from the previous one is 
<%= nameValue %>
</h1>
</body>
</html>