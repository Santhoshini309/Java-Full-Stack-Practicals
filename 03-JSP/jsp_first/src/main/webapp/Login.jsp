<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  <%String email = request.getParameter("email");
  String password=request.getParameter("password");
  if((email.equals("sam@123"))&&(password.equals("123"))){
		 out.println("Login successful");
		 out.println("<h4>"+email+"</h4>");
		 out.println("<h4>"+password+"</h4>");
	  }
  else{
	  out.println("Wrong inputs");
  }
  %>
</body>
</html>