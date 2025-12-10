<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.seguridadtech.usuarios.Usuario" %>

<html>
<head>
    <title>Listado de Usuarios</title>
</head>
<body>

<h2>Usuarios Registrados</h2>

<%
    List<Usuario> usuarios = (List<Usuario>) request.getAttribute("usuarios");

    if (usuarios == null) {
%>
    <p>No hay datos para mostrar. (¿Ingresaste directamente al JSP?)</p>

<%
    } else if (usuarios.isEmpty()) {
%>
    <p>No se encontraron usuarios en la base de datos.</p>

<%
    } else {
%>

<table border="1" cellpadding="5">
    <tr>
        <th>ID</th>
        <th>Usuario Login</th>
        <th>Documento</th>
        <th>Nombre Completo</th>
        <th>Correo</th>
        <th>Rol</th>
    </tr>

    <% for (Usuario u : usuarios) { %>
        <tr>
            <td><%= u.getIdUsuario() %></td>
            <td><%= u.getUsuarioLogin() %></td>
            <td><%= u.getNumeroDocumento() %></td>
            <td><%= u.getNombreCompleto() %></td>
            <td><%= u.getCorreo() %></td>
            <td><%= u.getIdRol() %></td>
        </tr>
    <% } %>

</table>

<%
    }
%>

</body>
</html>
