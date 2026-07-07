<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
  <title>Result</title>
</head>
<body>

<h1>Result</h1>

<%
  if(request.getAttribute("error") != null){
%>

<h2 style="color:red">
  <%=request.getAttribute("error")%>
</h2>

<%
}else{
%>

<h2>
  ${first}
  ${operator}
  ${second}
  =
  ${result}
</h2>

<%
  }
%>

<a href="index.jsp">Back</a>

</body>
</html>