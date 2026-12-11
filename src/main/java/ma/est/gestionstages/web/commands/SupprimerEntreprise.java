package ma.est.gestionstages.web.commands;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.gestionstages.service.EntrepriseService;
import ma.est.gestionstages.web.Commande;
import ma.est.gestionstages.web.Flash;
import ma.est.gestionstages.web.Param;

// POST /app/entreprises/supprimer (jamais en GET : une action qui modifie passe par POST)
public class SupprimerEntreprise implements Commande {

    private final EntrepriseService service;

    public SupprimerEntreprise(EntrepriseService service) {
        this.service = service;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        service.supprimer(Param.identifiant(req, "id"));
        Flash.set(req, "Entreprise supprimée.");
        return "redirect:/app/entreprises";
    }
}