<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ include file = "menu.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>register</title>
</head>
<body>
	<h2>Register here..</h2>
	<form action="Register" method="post">
		<pre>
		Name:<input type ="text" name = "name"/>
		Email:<input type ="text" name = "email"/>
		Mobile:<input type ="text" name = "mobile"/>
		City:<input type ="text" name = "city"/>
		<input type ="submit" value="save"/>
		
		
		</pre>
	</form>
	
	<%
			if(request.getAttribute("msg")!=null){
				out.print(request.getAttribute("msg"));
			}
		%>
		
		
</body>
</html>