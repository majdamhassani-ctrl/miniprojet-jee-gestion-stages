
package ma.est.gestionstages.web.commands;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.est.gestionstages.service.OffreService;
import ma.est.gestionstages.web.Commande;
import ma.est.gestionstages.web.Flash;

public class SupprimerOffre implements Commande {

    private OffreService service;

    public SupprimerOffre(OffreService service) {
        this.service = service;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp)
            throws Exception {

        int id = Integer.parseInt(req.getParameter("id"));

        service.supprimer(id);

        Flash.set(req, "Offre supprimée avec succès.");

        return "redirect:/app/offres";
    }
}
