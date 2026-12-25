<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
   <h1>Hello from jsp</h1>
   <%! public static int square(int num){
	       return num*num;
   }%>
   <%
   //request
   //response
    String name="Ram";
   //out
   out.println("<h5>"+name+"</h5>");
   %>
   <h1>name is : <%=name%></h1>
   <h1>Square of 4 is <%=square(4)%></h1>
</body>
</html>