<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Crear Acróstico</title>
</head>
<body>
    <h2>Crear Acróstico (Erika)</h2>
    <form action="insert" method="post">
        <label>Palabra base: <input type="text" name="palabra" required></label><br><br>
        <label>Contenido:<br>
            <textarea name="contenido" rows="5" cols="50" required></textarea>
        </label><br><br>
        <button type="submit">Crear</button>
    </form>
    <p><a href="list.jsp">Volver al listado</a></p>
</body>
</html>
