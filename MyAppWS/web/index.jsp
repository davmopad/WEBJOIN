<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
</head>
<body>
    <h2>Iniciar Sesión</h2>
    <form action="LoginServlet" method="POST">
        Correo: <input type="text" name="correo" required><br><br>
        Clave: <input type="password" name="contrasena" required><br><br>
        <input type="submit" value="Entrar">
    </form>
</body>
</html>