<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Conversion Result</title>
</head>

<body>

<h1>Conversion Result</h1>

<p>
    <%= request.getAttribute("startValue") %>
    <%= request.getAttribute("startType") %>

    =

    <%= request.getAttribute("result") %>
    <%= request.getAttribute("newType") %>
</p>

<a href="index.jsp">
    Convert Another
</a>

</body>
</html>