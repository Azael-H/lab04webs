package com.tecsup.servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;

@WebServlet("/conexion")
public class ConexionServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html; charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            String url = "jdbc:mysql://localhost:3306/tecsup?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String pass = "";

            try {

                Class.forName("com.mysql.cj.jdbc.Driver");


                try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                    if (conn != null && !conn.isClosed()) {
                        out.println("<p>Conexión establecida correctamente a la BD.</p>");
                    } else {
                        out.println("<p>No se pudo establecer la conexión.</p>");
                    }
                }
            } catch (Exception e) {
                out.printf("<p>Error conectando: %s</p>", e.getMessage());
            }
        }
    }
}
