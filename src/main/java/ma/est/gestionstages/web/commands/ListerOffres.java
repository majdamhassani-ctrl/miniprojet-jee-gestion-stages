package ma.est.gestionstages.web.commands;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.gestionstages.service.OffreService;
import ma.est.gestionstages.web.Commande;

// GET /app/offres
public class ListerOffres implements Commande {

    private final OffreService service;

    public ListerOffres(OffreService service) {
        this.service = service;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        req.setAttribute("offres", service.afficherTous());
        return "offres";
    }
}