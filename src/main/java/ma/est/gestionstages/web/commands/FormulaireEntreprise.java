package ma.est.gestionstages.web.commands;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.gestionstages.model.Entreprise;
import ma.est.gestionstages.service.EntrepriseService;
import ma.est.gestionstages.web.Commande;
import ma.est.gestionstages.web.Param;

// GET /app/entreprises/formulaire       -> formulaire vide (ajout)
// GET /app/entreprises/formulaire?id=3  -> formulaire rempli (modification)
public class FormulaireEntreprise implements Commande {

    private final EntrepriseService service;

    public FormulaireEntreprise(EntrepriseService service) {
        this.service = service;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        int id = Param.entier(req, "id", 0);
        Entreprise e = new Entreprise();
        if (id > 0) {
            e = service.chercherParId(id);
            if (e == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Entreprise introuvable");
                return null;
            }
        }
        req.setAttribute("entreprise", e);
        return "entreprise-form";
    }
}