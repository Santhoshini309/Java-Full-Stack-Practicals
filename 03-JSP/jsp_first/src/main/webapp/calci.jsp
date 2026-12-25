<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" errorPage="error.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <form action="calci.jsp">
    Number 1 : <input type="number" name="num1" value="10"> <br> <br>  
    Number 2 : <input type="number" name="num2" value="10"> <br> <br>  
    <select name="operation">
          <option value="Add">Add</option>
          <option value="Sub">Sub</option>
          <option value="Mul">Mul</option>
          <option value="Div">Div</option>
    </select>
    <button>Submit</button>
    </form>
    <% 
    String numString1=request.getParameter("num1");
	String numString2=request.getParameter("num2");
	String operation=request.getParameter("operation");
	if(numString1!=null && numString2!=null && operation!=null){
		int num1=Integer.parseInt(numString1);
		int num2=Integer.parseInt(numString2);
		
		switch(operation){
		  case "Add":  {
			  int res=num1+num2;
	   %>
	    <h1>Addition is <%=res%></h1>
	    <% 
	      break;
		  }//Case Add Close
	      case "Sub" : {
	    	  int res=num1-num2;
	     %>
	     <h1>Substraction is <%=res%></h1>
	     <% 
	      break;
		  }//Case Sub Close
	      case "Mul" : {
	    	  int res=num1*num2;
	     %>
	     <h1>Multiplication  is <%=res%></h1>
	     <% 
	      break;
		  }//Case Mul Close
	      case "Div" : {
	    	  int res=num1/num2;
	     %>
	     <h1>Division is <%=res%></h1>
	     <% 
	      break;
		  }//Case Div Close
		}//Switch Close
	}//if close3
	      %>
		
	
	
</body>
</html>