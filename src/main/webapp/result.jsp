<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List"%>
<%@ page import="indvidualproject.soloprojectwebsiteis350.converters.Conversion"%>
<%@ page import="java.util.List" %>


<!DOCTYPE html>
<html>
<head>
    <title>Conversion Result</title>
</head>

<body>

<h1>Conversion Result</h1>
<% List<Conversion> conversions = (List<Conversion>) request.getAttribute("conversions");
if(conversions !=null){
    %>

        <h2>
    Uploaded File Conversions Results</h2>
<table>
    <tr>
        <th>Starting Value</th>
        <th> Starting Type</th>
        <th> New Value</th>
        <th> New Type</th>
    </tr>
    <%
        for (Conversion conversion : conversions){

    %>
    <tr>
        <td><%= conversion.getStartValue() %></td>
        <td><%= conversion.getStartType() %></td>
        <td><%= conversion.getNewValue() %></td>
        <td><%= conversion.getNewType() %></td>
    </tr>
<%
    }
%>
</table>
<%
    }else{
%>

<h2>Conversions Results</h2>

<p>
    <%= request.getAttribute("startValue") %>
    <%= request.getAttribute("startType") %>

    =

    <%= request.getAttribute("result") %>
    <%= request.getAttribute("newType") %>
</p>
<%
    }
%>

<a href="index.jsp">
    Convert Another
</a>

</body>
</html>