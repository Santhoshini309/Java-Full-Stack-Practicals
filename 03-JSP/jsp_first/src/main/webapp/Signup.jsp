<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  <%String name=request.getParameter("name");
	String email=request.getParameter("email");
	String password=request.getParameter("password");
	long number=Long.parseLong(request.getParameter("number"));
	String role=request.getParameter("role");

	response.sendRedirect("Homepage.jsp");
	//out.println("<h1> Name : "+name+"</h1>");
	//out.println("Signup Successful");
	%>
</body>
</html>