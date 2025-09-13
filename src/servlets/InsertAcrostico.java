package servlets;

import dao.AcrosticoDAO;
import model.Acrostico;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "InsertAcrostico", urlPatterns = {"/insert"})
public class InsertAcrostico extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String palabra = request.getParameter("palabra");
        String contenido = request.getParameter("contenido");
        // Para simplificar usamos id_usuario = 1 (Erika)
        Acrostico acr = new Acrostico(1, palabra, contenido);
        AcrosticoDAO dao = new AcrosticoDAO();
        dao.insertar(acr);
        response.sendRedirect(request.getContextPath() + "/list.jsp");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/new.jsp");
    }
}
