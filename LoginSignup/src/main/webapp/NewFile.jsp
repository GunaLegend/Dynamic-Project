<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>First JSP Page</title>
</head>
<body>
	<h1>
		<%=new java.util.Date()%>

	</h1>
	<form action="add.jsp">
		Enter first number: <input type="text" name="t1"> Enter the
		second number: <input type="text" name="t2"> 

		<textarea type="text" name="message" rows=7></textarea>
		<br> <input type="radio" name="format" value="bold" /> <label>Bold</label>
		<input type="radio" name="format" value="italic" /> <label>Italic</label>
		<input type="radio" name="format" value="underline" /> <label>Underline</label>

		<button type="submit">Submit</button>
		<input type="reset"
			value="Reset">
		
	</form>



</body>
<!--
 

1. Code Related Tags
Scriplet
Expression
Declaration


2. Standard action tags
-Forward action
-include action
-useBEan action

3.Directive tags
-page directive 
include directive
taglib directive


9 implicit objects
request
response 
out
config
page
sesssion
application
exception
pagecontext

  -->


</html>