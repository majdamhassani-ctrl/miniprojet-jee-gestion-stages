package ma.est.gestionstages.web;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// Chaîne de responsabilité : mappé sur /app/* (et NON /*) pour que le CSS reste accessible.
@WebFilter("/app/*")
public class FiltreConnexion implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest r = (HttpServletRequest) req;
        HttpServletResponse s = (HttpServletResponse) resp;

        // la page de connexion elle-même reste accessible
        boolean pageLogin = r.getRequestURI().equals(r.getContextPath() + "/app/login");

        HttpSession session = r.getSession(false);
        boolean connecte = session != null && session.getAttribute("user") != null;

        if (pageLogin || connecte) {
            chain.doFilter(req, resp);                              // maillon suivant
        } else {
            s.sendRedirect(r.getContextPath() + "/app/login");     // la chaîne s'arrête ici
        }
    }
}