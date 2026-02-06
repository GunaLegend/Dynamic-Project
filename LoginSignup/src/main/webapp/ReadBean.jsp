<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <jsp:useBean id="personBean" scope="session" class="bean.Person">
   <jsp:setProperty name="personBean" property ="*"/>
   
    </jsp:useBean>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>
Welcome
<jsp:getProperty property="firstName" name="personBean"/>
<jsp:getProperty property="lastName" name="personBean"/>

</h1>
</body>
</html>