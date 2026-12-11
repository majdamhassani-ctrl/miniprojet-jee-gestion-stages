package ma.est.gestionstages.web.commands;

import java.sql.Date;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.est.gestionstages.model.Offre;
import ma.est.gestionstages.service.OffreService;
import ma.est.gestionstages.service.ValidationException;
import ma.est.gestionstages.web.Commande;

public class EnregistrerOffre implements Commande {

    private final OffreService service;

    public EnregistrerOffre(OffreService service) {
        this.service = service;
    }

    @Override
    public String executer(HttpServletRequest req,
                           HttpServletResponse resp) throws Exception {

        String id = req.getParameter("id");
        String titre = req.getParameter("titre");
        String description = req.getParameter("description");
        String dateLimite = req.getParameter("dateLimite");
        String entrepriseId = req.getParameter("entrepriseId");

        // L'offre est remplie d'abord : en cas d'erreur, le formulaire garde ce qui a été saisi
        Offre offre = new Offre();
        offre.setTitre(titre == null ? "" : titre.trim());
        offre.setDescription(description == null ? "" : description.trim());
        req.setAttribute("offre", offre);

        try {
            // id absent ou 0 = ajout ; id > 0 = modification
            int identifiant = (id == null || id.trim().isEmpty()) ? 0 : Integer.parseInt(id.trim());
            if (identifiant < 0) {
                req.setAttribute("erreur", "ID offre invalide.");
                return "offre-form";
            }
            offre.setId(identifiant);

            if (offre.getTitre().isEmpty()
                    || offre.getDescription().isEmpty()
                    || dateLimite == null || dateLimite.trim().isEmpty()
                    || entrepriseId == null || entrepriseId.trim().isEmpty()) {
                req.setAttribute("erreur", "Tous les champs sont obligatoires.");
                return "offre-form";
            }

            offre.setDateLimite(Date.valueOf(dateLimite.trim()));

            int idEntreprise = Integer.parseInt(entrepriseId.trim());
            if (idEntreprise <= 0) {
                req.setAttribute("erreur", "ID entreprise invalide.");
                return "offre-form";
            }
            offre.setEntrepriseId(idEntreprise);

            if (identifiant == 0) {
                service.enregistrer(offre);
            } else {
                service.modifier(offre);
            }

            return "redirect:/app/offres";

        } catch (ValidationException e) {
            req.setAttribute("erreur", e.getMessage());
            return "offre-form";
        } catch (IllegalArgumentException e) {   // date ou nombre mal formé
            req.setAttribute("erreur", "Vérifiez la date et les identifiants.");
            return "offre-form";
        }
    }
}