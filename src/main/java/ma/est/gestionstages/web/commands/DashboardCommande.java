package ma.est.gestionstages.web.commands;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.gestionstages.service.CandidatureService;
import ma.est.gestionstages.service.EntrepriseService;
import ma.est.gestionstages.service.OffreService;
import ma.est.gestionstages.web.Commande;

// GET /app/dashboard : tableau de bord (remplace DashboardServlet)
public class DashboardCommande implements Commande {

    private final EntrepriseService entrepriseService;
    private final OffreService offreService;
    private final CandidatureService candidatureService;

    public DashboardCommande(EntrepriseService entrepriseService,
                             OffreService offreService,
                             CandidatureService candidatureService) {
        this.entrepriseService = entrepriseService;
        this.offreService = offreService;
        this.candidatureService = candidatureService;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        req.setAttribute("nbEntreprises", entrepriseService.afficherTous().size());
        req.setAttribute("nbOffres", offreService.afficherTous().size());
        req.setAttribute("nbCandidatures", candidatureService.afficherTous().size());
        return "dashboard";
    }
}