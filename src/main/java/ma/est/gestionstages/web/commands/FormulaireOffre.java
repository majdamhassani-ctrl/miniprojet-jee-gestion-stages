
package ma.est.gestionstages.web.commands;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.est.gestionstages.model.Offre;
import ma.est.gestionstages.service.OffreService;
import ma.est.gestionstages.web.Commande;

public class FormulaireOffre implements Commande {

    private final OffreService service;

    public FormulaireOffre(OffreService service) {
        this.service = service;
    }

    @Override
    public String executer(HttpServletRequest req,
                           HttpServletResponse resp) throws Exception {

        String id = req.getParameter("id");

        if (id != null && !id.trim().isEmpty()) {
            int identifiant = Integer.parseInt(id);

            Offre offre = service.chercherParId(identifiant);

            if (offre == null) {
                req.setAttribute("erreur", "Offre introuvable.");
                return "offres";
            }

            req.setAttribute("offre", offre);
        }

        return "offre-form";
    }
}
