package com.mycompany.controlgastoswebf;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/procesarformulario")
public class ProcesarFormulario extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String categoria = request.getParameter("categoria");
        String monto = request.getParameter("monto");
        String descripcion = request.getParameter("descripcion");

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            out.println("<html><body style='font-family:Arial;'>");
            out.println("<h2>Gasto Registrado</h2>");
            out.println("<p>Nombre: " + nombre + "</p>");
            out.println("<p>Categoría: " + categoria + "</p>");
            out.println("<p>Monto: $" + monto + "</p>");
            out.println("<p>Descripción: " + (descripcion == null || descripcion.isEmpty() ? "N/A" : descripcion) + "</p>");
            out.println("<a href='index.html'>Volver</a>");
            out.println("</body></html>");
        }
    }
}