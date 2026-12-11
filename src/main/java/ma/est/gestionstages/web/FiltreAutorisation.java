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

@WebFilter("/app/*")
public class FiltreAutorisation implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp,
            FilterChain chain) throws IOException, ServletException {

        HttpServletRequest r = (HttpServletRequest) req;
        HttpServletResponse s = (HttpServletResponse) resp;

        HttpSession session = r.getSession(false);

        if (session != null && session.getAttribute("user") != null) {

            UtilisateurSession user =
                    (UtilisateurSession) session.getAttribute("user");

            String chemin = r.getPathInfo();

            if (chemin == null) {
                chemin = "/";
            }

            String cle = r.getMethod() + " " + chemin;

            if (!Droits.autorise(cle, user.getRole())) {
                s.sendError(HttpServletResponse.SC_FORBIDDEN);
                return;
            }
        }

        chain.doFilter(req, resp);
    }
}