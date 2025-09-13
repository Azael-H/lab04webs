package com.tecsup.servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/operaciones")
public class ServletOperaciones extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String sNum1 = req.getParameter("num1");
        String sNum2 = req.getParameter("num2");
        String op = req.getParameter("op"); // suma | resta | multiplicacion | division
        resp.setContentType("text/html; charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            double n1 = 0, n2 = 0;
            try {
                n1 = Double.parseDouble(sNum1);
                n2 = Double.parseDouble(sNum2);
            } catch (Exception e) {
                out.println("<p>Parámetros numéricos inválidos.</p>");
                return;
            }
            double resultado = 0;
            String simbolo = "";
            switch ((op == null) ? "" : op.toLowerCase()) {
                case "suma":
                case "sum":
                case "add":
                    resultado = n1 + n2; simbolo = "+";
                    break;
                case "resta":
                case "sub":
                    resultado = n1 - n2; simbolo = "-";
                    break;
                case "multiplicacion":
                case "multiplicar":
                case "mul":
                case "x":
                    resultado = n1 * n2; simbolo = "×";
                    break;
                case "division":
                case "div":
                    simbolo = "÷";
                    if (n2 == 0) {
                        out.println("<p>Error: División por cero.</p>");
                        return;
                    }
                    resultado = n1 / n2;
                    break;
                default:
                    out.println("<p>Operación no reconocida. Use op=suma|resta|multiplicacion|division</p>");
                    return;
            }
            out.println("<html><body>");
            out.printf("<h3>%s %s %s = %.2f</h3>", n1, simbolo, n2, resultado);
            out.println("</body></html>");
        }
    }
}
