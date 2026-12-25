<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <%
    String a=request.getParameter("n1");
	String b=request.getParameter("n2");
	String operation=request.getParameter("operation");
	
	int n1=Integer.parseInt(a);
	int n2=Integer.parseInt(b);
	int result=0;
	 switch(operation){
	 case "add" : result=n1+n2; break;
	 case "sub" : result=n1-n2; break;
	 case "multiply" : result=n1*n2; break;
	 case "divide" : if(n2!=0) result=n1/n2; break;
	 }
	 out.println("<h3> Result of :"+n1+" and "+n2+" is "+result+"</h3>");
	
	%>

</body>
</html>