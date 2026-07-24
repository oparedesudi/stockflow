package co.com.stockflow.controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Verifica que la API esté desplegada.
 */
@WebServlet(name = "HealthServlet", urlPatterns = {"/health"})
public class HealthServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {
        response.setStatus(HttpServletResponse.SC_OK);
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json");

        String body = "{\n"
                + "  \"status\": \"ok\",\n"
                + "  \"application\": \"StockFlowAPI\",\n"
                + "  \"version\": \"0.1.0\",\n"
                + "  \"message\": \"API disponible. Estructura inicial del proyecto.\"\n"
                + "}";

        try (PrintWriter writer = response.getWriter()) {
            writer.print(body);
        }
    }
}
