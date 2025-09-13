package com.tecsup.servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/curso")
public class CursoServlet extends HttpServlet {

    private String url = "jdbc:mysql://localhost:3306/tecsup?useSSL=false&serverTimezone=UTC";
    private String user = "root";
    private String pass = "";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html; charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {

            out.println("<html><head><title>Cursos</title></head><body>");
            out.println("<h2>Lista de Cursos</h2>");

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                try (Connection conn = DriverManager.getConnection(url, user, pass);
                     PreparedStatement ps = conn.prepareStatement("SELECT * FROM curso");
                     ResultSet rs = ps.executeQuery()) {

                    out.println("<table border='1' cellpadding='5'>");
                    out.println("<tr><th>ID</th><th>Nombre</th><th>Horas</th><th>Precio</th></tr>");
                    while (rs.next()) {
                        out.printf("<tr><td>%d</td><td>%s</td><td>%d</td><td>%.2f</td></tr>",
                                rs.getInt("id"),
                                rs.getString("nombre"),
                                rs.getInt("horas"),
                                rs.getDouble("precio"));
                    }
                    out.println("</table>");
                }
            } catch (Exception e) {
                out.println("<p>Error al listar cursos: " + e.getMessage() + "</p>");
            }

            out.println("<h3>Agregar nuevo curso</h3>");
            out.println("<form method='post' action='curso'>");
            out.println("Nombre: <input type='text' name='nombre' required><br><br>");
            out.println("Horas: <input type='number' name='horas' required><br><br>");
            out.println("Precio: <input type='number' step='0.01' name='precio' required><br><br>");
            out.println("<button type='submit'>Guardar</button>");
            out.println("</form>");

            out.println("</body></html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String nombre = req.getParameter("nombre");
        String horasStr = req.getParameter("horas");
        String precioStr = req.getParameter("precio");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass);
                 PreparedStatement ps = conn.prepareStatement(
                         "INSERT INTO curso (nombre, horas, precio) VALUES (?, ?, ?)")) {

                ps.setString(1, nombre);
                ps.setInt(2, Integer.parseInt(horasStr));
                ps.setDouble(3, Double.parseDouble(precioStr));
                ps.executeUpdate();

            }
        } catch (Exception e) {
            resp.getWriter().println("<p>Error al insertar curso: " + e.getMessage() + "</p>");
            return;
        }

        resp.sendRedirect("curso");
    }
}
