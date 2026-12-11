package ma.est.gestionstages.web.commands;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.gestionstages.model.Entreprise;
import ma.est.gestionstages.service.EntrepriseService;
import ma.est.gestionstages.service.ValidationException;
import ma.est.gestionstages.web.Commande;
import ma.est.gestionstages.web.Flash;
import ma.est.gestionstages.web.Param;

// POST /app/entreprises/enregistrer : ajout (id = 0) ou modification (id > 0), puis PRG
public class EnregistrerEntreprise implements Commande {

    private final EntrepriseService service;

    public EnregistrerEntreprise(EntrepriseService service) {
        this.service = service;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        Entreprise e = new Entreprise();
        e.setId(Param.entier(req, "id", 0));
        e.setNom(Param.texte(req, "nom"));
        e.setAdresse(Param.texte(req, "adresse"));
        e.setEmail(Param.texte(req, "email"));

        try {
            if (e.getId() == 0) {
                service.ajouter(e);
                Flash.set(req, "Entreprise ajoutée avec succès.");
            } else {
                service.modifier(e);
                Flash.set(req, "Entreprise modifiée avec succès.");
            }
        } catch (ValidationException ex) {
            // échec : rien n'est enregistré, on réaffiche le formulaire avec les valeurs saisies
            req.setAttribute("entreprise", e);
            req.setAttribute("erreur", ex.getMessage());
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return "entreprise-form";
        }
        return "redirect:/app/entreprises";   // Post-Redirect-Get
    }
}
