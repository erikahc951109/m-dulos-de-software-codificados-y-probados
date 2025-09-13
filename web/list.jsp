<%@page import="dao.AcrosticoDAO, model.Acrostico, java.util.List" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Listado de Acrósticos</title>
</head>
<body>
    <h2>Listado de Acrósticos</h2>
    <p><a href="new.jsp">Crear nuevo</a> | <a href="index.jsp">Inicio</a></p>
    <table border="1" cellpadding="6">
        <tr><th>ID</th><th>Usuario</th><th>Palabra</th><th>Contenido</th><th>Acciones</th></tr>
        <%
            AcrosticoDAO dao = new AcrosticoDAO();
            List<Acrostico> lista = dao.listar();
            for(Acrostico a : lista) {
        %>
        <tr>
            <td><%= a.getId() %></td>
            <td><%= a.getIdUsuario() %></td>
            <td><%= a.getPalabraBase() %></td>
            <td><%= a.getContenido() %></td>
            <td><a href="delete?id=<%= a.getId() %>" onclick="return confirm('Eliminar?')">Eliminar</a></td>
        </tr>
        <% } %>
    </table>
</body>
</html>
