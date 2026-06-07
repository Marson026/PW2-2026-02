package hnuth.servlet202602;

import java.io.*;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
//porque asi
@WebServlet(name = "login", value = "/login")
public class HelloServlet extends HttpServlet {
    private String message;

    public void init() {
        message = "Has iniciado sesion exitosamente";
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // Responder con UTF-8
        response.setContentType("text/html;charset=UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // normalizar valores (null-safe)
        String e = (email == null) ? "" : email.trim();
        String p = (password == null) ? "" : password;

        PrintWriter out = response.getWriter();
        out.println("<!doctype html><html lang=\"es\"><head><meta charset=\"utf-8\">"
                + "<meta name=\"viewport\" content=\"width=device-width,initial-scale=1\">"
                + "<title>Login</title>");
        out.println("<link rel=\"stylesheet\" href=\"" + request.getContextPath() + "/css/styles.css\">");
        out.println("</head><body>");
        out.println("<div class=\"card\">");

        // Verifica si las credenciales son correctas
        if ("mjsaenzb026@gmail.com".equalsIgnoreCase(e) && "998877".equals(p)) {
            out.println("<div class=\"ok\"><h1>Hola " + escapeHtml(e) + "</h1><p>" + escapeHtml(message) + "</p></div>");
            out.println("<p><a href='" + request.getContextPath() + "/'>Regresar</a></p>");
        } else {
            out.println("<div class=\"error\"><h1>Credenciales incorrectas</h1><p>Verifica tu correo y contraseña e intenta nuevamente.</p></div>");
            out.println("<p><a href='" + request.getContextPath() + "/'>Reintentar</a></p>");
        }

        out.println("</div></body></html>");
    }


    // Simple HTML escaper to avoid injecting markup
    private String escapeHtml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#x27;");
    }
}