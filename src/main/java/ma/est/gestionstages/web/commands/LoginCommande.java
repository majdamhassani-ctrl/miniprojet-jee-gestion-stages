package ma.est.gestionstages.web.commands;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.gestionstages.model.Utilisateur;
import ma.est.gestionstages.service.UtilisateurService;
import ma.est.gestionstages.web.Commande;
import ma.est.gestionstages.web.UtilisateurSession;

// GET  /app/login : affiche le formulaire
// POST /app/login : vérifie, ouvre la session, redirige (Post-Redirect-Get)
public class LoginCommande implements Commande {

    private final UtilisateurService service;

    public LoginCommande(UtilisateurService service) {
        this.service = service;   // reçu par le constructeur (principe D)
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp) throws Exception {

        if (req.getMethod().equals("GET")) {
            return "login";
        }

        String email = req.getParameter("email");
        String motDePasse = req.getParameter("motDePasse");

        Utilisateur u = service.authentifier(email, motDePasse);

        if (u == null) {
            req.setAttribute("erreur", "Email ou mot de passe incorrect.");
            return "login";
        }

        req.getSession();           // s'assure qu'une session existe
        req.changeSessionId();      // anti-fixation de session
        req.getSession().setAttribute("user",
                new UtilisateurSession(u.getId(), u.getNom(), u.getRole()));

        return "redirect:/app/dashboard";   // PRG : on évite le double envoi du formulaire
    }
}