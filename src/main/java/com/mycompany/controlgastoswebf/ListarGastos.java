package com.mycompany.controlgastoswebf;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.mycompany.controlgastoswebf.dao.GastoDAO;
import com.mycompany.controlgastoswebf.modelo.Gasto;

@WebServlet("/listargastos")
public class ListarGastos extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {

            GastoDAO dao = new GastoDAO();
            List<Gasto> lista = dao.listarGastos();

            out.println("<html><body style='font-family:Segoe UI; background:#1c1c1c; color:#fff;'>");
            out.println("<h2 style='text-align:center;'>Lista de Gastos</h2>");

            out.println("<table border='1' style='margin:auto; border-collapse:collapse; width:80%;'>");
            out.println("<tr style='background:#f5d300; color:#000;'>");
            out.println("<th>Nombre</th><th>Categoría</th><th>Monto</th><th>Descripción</th>");
            out.println("</tr>");

            for (Gasto g : lista) {
                out.println("<tr>");
                out.println("<td>" + g.getNombre() + "</td>");
                out.println("<td>" + g.getCategoria() + "</td>");
                out.println("<td>$" + g.getMonto() + "</td>");
                out.println("<td>" + g.getDescripcion() + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");

            out.println("<br><div style='text-align:center;'>");
            out.println("<a href='index.html' style='color:#f5d300;'>Volver</a>");
            out.println("</div>");

            out.println("</body></html>");
        }
    }
}