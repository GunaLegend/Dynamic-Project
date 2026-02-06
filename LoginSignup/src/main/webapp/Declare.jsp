<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%!%>
	<% int a=33; %>
	<% int b=33; %>
	
	
	<h1>The sum of two numbers <%= a%> and <%=b %> is <%= ForJsp.jsp.add(a,b) %></h1>
	<ul>
		
<% String [] val   = request.getParameterValues("colour");
int i =0;%>	
<% for(String va : val){
	i++;
	
	out.println( "<li style=\"color:" + va +" \"> " +"The colour " + i +" " + va +  "</li>");
	
}
%>
	</ul>
	
</body>
</html>