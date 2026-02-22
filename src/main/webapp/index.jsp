<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>login</title>
</head>
<body>
<h2>Loging here..</h2>
<form action="login" method = "post">
  email <input type="text" name = "email"/>
  password <input type = "password" name="password"/>
  <input type="submit" value = " Login"/>
  </form>
  <%
   	if(request.getAttribute("error")!=null){
   		out.print(request.getAttribute("error"));
   	}
  %>

</body>
</html>