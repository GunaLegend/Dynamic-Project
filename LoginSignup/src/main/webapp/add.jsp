<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.Date,java.sql.*"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<div style="text-align:center">

		<%
		String s1 = request.getParameter("t1");
		String s2 = request.getParameter("t2");

		int n1 = 0;
		int n2 = 0;

		if (s1 != null && s2 != null ) {
			n1 = Integer.parseInt(s1);
			n2 = Integer.parseInt(s2);
		}
		%>



		<%
		for (int i = 1; i <= 10; i++) {
			if(i%2==0){
				out.println("<p style=\"color :Red\"> ");
			}
			else{
				out.println("<p style=\"color :Blue\"> ");

			}
			out.println(i + " x " + n1 + " = " + (i * n1) + "<br>");
		
			out.println("</p>");
		}
		out.println("<br>");
		%>
		
		
<% String message = request.getParameter("message");
String form = request.getParameter("format");
 
if(form.equals("bold")){
out.println("<b>"+message+"</b>");
}
else if(form.equals("italic")){
out.println("<i>"+message+"</i>");
}
else if(form.equals("underline")){
out.println("<u>"+message+"</u>");
}
%>
 

	</div>
</body>
</html>