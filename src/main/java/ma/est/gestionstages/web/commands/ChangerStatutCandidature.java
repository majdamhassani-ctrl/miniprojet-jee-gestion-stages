package ma.est.gestionstages.web.commands;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.gestionstages.service.CandidatureService;
import ma.est.gestionstages.service.ValidationException;
import ma.est.gestionstages.web.Commande;
import ma.est.gestionstages.web.Flash;
import ma.est.gestionstages.web.Param;
import ma.est.gestionstages.web.RequeteInvalideException;

// POST /app/candidatures/statut : l'administrateur accepte ou refuse une candidature, puis PRG
public class ChangerStatutCandidature implements Commande {

    private final CandidatureService service;

    public ChangerStatutCandidature(CandidatureService service) {
        this.service = service;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        int id = Param.identifiant(req, "id");
        String action = Param.texte(req, "action");

        String statut;
        if ("accepter".equals(action)) {
            statut = CandidatureService.ACCEPTEE;
        } else if ("refuser".equals(action)) {
            statut = CandidatureService.REFUSEE;
        } else {
            throw new RequeteInvalideException("Action invalide");
        }

        try {
            service.changerStatut(id, statut);
            Flash.set(req, "Le statut de la candidature a été mis à jour.");
        } catch (ValidationException e) {
            Flash.setErreur(req, e.getMessage());
        }
        return "redirect:/app/candidatures";
    }
}