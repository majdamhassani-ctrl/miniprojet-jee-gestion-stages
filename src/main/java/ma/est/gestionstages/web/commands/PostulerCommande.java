package ma.est.gestionstages.web.commands;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.gestionstages.service.CandidatureService;
import ma.est.gestionstages.service.ValidationException;
import ma.est.gestionstages.web.Commande;
import ma.est.gestionstages.web.Flash;
import ma.est.gestionstages.web.Param;
import ma.est.gestionstages.web.UtilisateurSession;

// POST /app/candidatures/postuler : l'etudiant connecte postule a une offre, puis PRG
public class PostulerCommande implements Commande {

    private final CandidatureService service;

    public PostulerCommande(CandidatureService service) {
        this.service = service;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        UtilisateurSession user = (UtilisateurSession) req.getSession().getAttribute("user");
        int offreId = Param.identifiant(req, "offreId");

        try {
            service.postuler(user.getId(), offreId);
            Flash.set(req, "Votre candidature a bien été envoyée.");
            return "redirect:/app/candidatures";
        } catch (ValidationException e) {
            Flash.setErreur(req, e.getMessage());
            return "redirect:/app/offres";
        }
    }
}