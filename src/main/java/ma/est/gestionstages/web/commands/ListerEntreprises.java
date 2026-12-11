package ma.est.gestionstages.web.commands;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.gestionstages.service.EntrepriseService;
import ma.est.gestionstages.web.Commande;

// GET /app/entreprises
public class ListerEntreprises implements Commande {

    private final EntrepriseService service;

    public ListerEntreprises(EntrepriseService service) {
        this.service = service;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        req.setAttribute("entreprises", service.afficherTous());   // le contrôleur prépare, la vue affiche
        return "entreprises";
    }
}