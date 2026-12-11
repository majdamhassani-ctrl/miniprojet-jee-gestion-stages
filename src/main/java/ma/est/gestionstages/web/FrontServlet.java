package ma.est.gestionstages.web;

import java.io.IOException;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Contrôleur frontal : toutes les URL /app/* passent ici.
@WebServlet(urlPatterns = "/app/*", loadOnStartup = 1)
public class FrontServlet extends HttpServlet {

    private Map<String, Commande> commandes;

    @SuppressWarnings("unchecked")
    @Override
    public void init() throws ServletException {
        commandes = (Map<String, Commande>) getServletContext().getAttribute("commandes");
        if (commandes == null) {
            throw new ServletException("Table des commandes absente : écouteur Demarrage manquant ?");
        }
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String chemin = req.getPathInfo();
        if (chemin == null) {
            chemin = "/";
        }
        String cle = req.getMethod() + " " + chemin;

        Commande c = commandes.get(cle);
        if (c == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        try {
            String vue = c.executer(req, resp);

            if (resp.isCommitted() || vue == null) {
                return;                                   // la commande a déjà répondu (sendError...)
            }
            if (vue.startsWith("redirect:")) {
                resp.sendRedirect(req.getContextPath() + vue.substring("redirect:".length()));
            } else {
                Flash.exposer(req);                       // message flash, juste avant la vue
                req.getRequestDispatcher("/WEB-INF/vues/" + vue + ".jsp").forward(req, resp);
            }

        } catch (RequeteInvalideException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        } catch (Exception e) {
            log("Erreur sur " + cle, e);
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}