package ma.est.gestionstages.web.commands;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ma.est.gestionstages.web.Commande;

// POST /app/logout
public class LogoutCommande implements Commande {

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp) throws Exception {

        HttpSession s = req.getSession(false);
        if (s != null) {
            s.invalidate();   // déconnexion
        }
        return "redirect:/app/login";
    }
}