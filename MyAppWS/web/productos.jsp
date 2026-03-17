<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Productos</title>
</head>
<body>
    <h2>Bienvenido, <%= session.getAttribute("nombre") %></h2>
    
    <table border="1">
        <tr>
            <th>Producto</th>
            <th>Precio</th>
            <th>Creado por</th>
        </tr>
        <%
            List<String[]> productos = (List<String[]>) request.getAttribute("productos");
            if (productos != null) {
                for (String[] p : productos) {
        %>
        <tr>
            <td><%= p[0] %></td>
            <td><%= p[1] %></td>
            <td><%= p[2] %></td>
        </tr>
        <%
                }
            }
        %>
    </table>
    <br>
    <a href="index.jsp">Volver al Login</a>
</body>
</html>