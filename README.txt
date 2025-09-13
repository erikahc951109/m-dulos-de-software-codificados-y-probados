Proyecto web básico Pluma Libre - Erika
--------------------------------------

Instrucciones rápidas:

1. Requisitos:
   - NetBeans o cualquier IDE que soporte proyectos web Java (Servlets/JSP).
   - Apache Tomcat (o el servidor que uses) configurado en el IDE.
   - MySQL (XAMPP) con la base de datos 'pluma_libre' creada.
   - Añadir el driver JDBC (mysql-connector-j-8.x.x.jar) dentro de la carpeta 'lib' o en las librerías del proyecto.

2. Estructura principal:
   - src/model: clase Acrostico.java
   - src/dao: AcrosticoDAO.java
   - src/servlets: InsertAcrostico.java, DeleteAcrostico.java
   - web/: index.jsp, new.jsp, list.jsp
   - web/WEB-INF/web.xml
   - lib/: aquí coloca el mysql-connector-j-8.x.x.jar

3. Uso:
   - Importa el proyecto en NetBeans (File > New Project > Java Web > Web Application) o crea uno nuevo y copia las carpetas 'src' y 'web' dentro.
   - Agrega el driver JDBC en Project Properties > Libraries > Add JAR/Folder, o coloca el .jar en web/WEB-INF/lib.
   - Asegúrate de que AcrosticoDAO tiene la URL/USER/PASSWORD correctos para tu MySQL.
   - Ejecuta el proyecto en Tomcat y visita http://localhost:8080/PlumaLibreWeb_Erika/index.jsp

Nota: el proyecto usa por defecto id_usuario=1 (Erika) para crear acrósticos. Puedes cambiarlo en el servlet InsertAcrostico si deseas usar otro usuario.
