package com.mycompany.controlgastoswebf;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// IMPORTS CLAVE
import com.mycompany.controlgastoswebf.modelo.Gasto;
import com.mycompany.controlgastoswebf.dao.GastoDAO;

@WebServlet("/procesarformulario")
public class ProcesarFormulario extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obtener datos del formulario
        String nombre = request.getParameter("nombre");
        String categoria = request.getParameter("categoria");
        String montoStr = request.getParameter("monto");
        String descripcion = request.getParameter("descripcion");

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {

            // Validación básica
            if (nombre == null || nombre.isEmpty()) {
                out.println("<h3>El nombre es obligatorio</h3>");
                return;
            }

            try {
                // Convertir monto
                double monto = Double.parseDouble(montoStr);

                // Crear objeto gasto
                Gasto gasto = new Gasto(nombre, categoria, monto, descripcion);

                // Guardar en base de datos
                GastoDAO dao = new GastoDAO();
                boolean guardado = dao.guardarGasto(gasto);

                // Respuesta visual
                out.println("<html><body style='font-family:Segoe UI; background-color:#1c1c1c; color:#fff; padding:40px;'>");
                out.println("<div style='background-color:#000000cc; padding:20px; border-radius:12px; width:400px; margin:auto; box-shadow:0 0 20px #f5d300;'>");

                if (guardado) {
                    out.println("<h2 style='color:#f5d300;'>Gasto registrado correctamente</h2>");
                } else {
                    out.println("<h2 style='color:red;'>Error al registrar gasto</h2>");
                }

                out.println("<a href='index.html' style='color:#f5d300;'>Volver</a>");
                out.println("</div></body></html>");

            } catch (NumberFormatException e) {
                out.println("<h3>Error: el monto debe ser un número válido</h3>");
            }
        }
    }
}