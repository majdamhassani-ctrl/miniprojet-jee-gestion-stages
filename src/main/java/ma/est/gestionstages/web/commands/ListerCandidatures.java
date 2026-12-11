package ma.est.gestionstages.web.commands;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.gestionstages.model.Candidature;
import ma.est.gestionstages.model.Offre;
import ma.est.gestionstages.service.CandidatureService;
import ma.est.gestionstages.service.OffreService;
import ma.est.gestionstages.web.Commande;
import ma.est.gestionstages.web.UtilisateurSession;

// GET /app/candidatures : tout pour l'administrateur, seulement les siennes pour l'etudiant
public class ListerCandidatures implements Commande {

    private final CandidatureService service;
    private final OffreService offreService;

    public ListerCandidatures(CandidatureService service, OffreService offreService) {
        this.service = service;
        this.offreService = offreService;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        UtilisateurSession user = (UtilisateurSession) req.getSession().getAttribute("user");

        List<Candidature> liste = "ADMIN".equals(user.getRole())
                ? service.afficherTous()
                : service.afficherParUtilisateur(user.getId());

        // id de l'offre -> titre, pour afficher un nom lisible dans la liste
        Map<Integer, String> titres = new HashMap<>();
        for (Offre o : offreService.afficherTous()) {
            titres.put(o.getId(), o.getTitre());
        }

        req.setAttribute("candidatures", liste);
        req.setAttribute("titres", titres);
        return "candidatures";
    }
}