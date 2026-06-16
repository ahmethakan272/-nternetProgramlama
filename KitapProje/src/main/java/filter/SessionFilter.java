package filter;

import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebFilter(urlPatterns = {"/app/*", "/panel/*"})
public class SessionFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;

        String loginURL = request.getContextPath() + "/login.xhtml";

        Object user = request.getSession().getAttribute("kullanıcı");

        boolean loggedIn = user != null;

        String path = request.getRequestURI();

        boolean loginRequest = path.contains("login.xhtml");
        boolean registerRequest = path.contains("register.xhtml");

        // LOGIN veya REGISTER serbest
        if (loginRequest || registerRequest) {
            if (loggedIn) {
                response.sendRedirect(request.getContextPath() + "/index.xhtml");
            } else {
                chain.doFilter(req, resp);
            }
            return;
        }

        // LOGIN KONTROL
        if (loggedIn) {
            chain.doFilter(req, resp);
        } else {

            // AJAX request
            if (isAJAXRequest(request)) {
                response.setContentType("text/xml");
                response.setCharacterEncoding("UTF-8");

                response.getWriter().write(
                        "<?xml version='1.0' encoding='UTF-8'?>" +
                                "<partial-response><redirect url='" + loginURL + "'/></partial-response>"
                );
            } else {
                response.sendRedirect(loginURL);
            }
        }
    }

    private boolean isAJAXRequest(HttpServletRequest request) {
        String facesRequest = request.getHeader("Faces-Request");
        return "partial/ajax".equals(facesRequest);
    }
}