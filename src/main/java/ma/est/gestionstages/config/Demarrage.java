package ma.est.gestionstages.config;

import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import ma.est.gestionstages.service.UtilisateurService;
import ma.est.gestionstages.service.EntrepriseService;
import ma.est.gestionstages.service.OffreService;
import ma.est.gestionstages.service.CandidatureService;

import ma.est.gestionstages.service.impl.UtilisateurServiceImpl;
import ma.est.gestionstages.service.impl.EntrepriseServiceImpl;
import ma.est.gestionstages.service.impl.OffreServiceImpl;
import ma.est.gestionstages.service.impl.CandidatureServiceImpl;

import ma.est.gestionstages.web.Commande;

import ma.est.gestionstages.web.commands.LoginCommande;
import ma.est.gestionstages.web.commands.LogoutCommande;
import ma.est.gestionstages.web.commands.DashboardCommande;

import ma.est.gestionstages.web.commands.ListerEntreprises;
import ma.est.gestionstages.web.commands.FormulaireEntreprise;
import ma.est.gestionstages.web.commands.EnregistrerEntreprise;
import ma.est.gestionstages.web.commands.SupprimerEntreprise;

import ma.est.gestionstages.web.commands.ListerOffres;
import ma.est.gestionstages.web.commands.FormulaireOffre;
import ma.est.gestionstages.web.commands.EnregistrerOffre;
import ma.est.gestionstages.web.commands.SupprimerOffre;

import ma.est.gestionstages.web.commands.ListerCandidatures;
import ma.est.gestionstages.web.commands.PostulerCommande;
import ma.est.gestionstages.web.commands.ChangerStatutCandidature;

@WebListener
public class Demarrage implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {

        ServletContext ctx = event.getServletContext();

        UtilisateurService utilisateurService = new UtilisateurServiceImpl();
        EntrepriseService entrepriseService = new EntrepriseServiceImpl();
        OffreService offreService = new OffreServiceImpl();
        CandidatureService candidatureService = new CandidatureServiceImpl();

        Map<String, Commande> commandes = new HashMap<>();

        commandes.put("GET /", (req, resp) -> "redirect:/app/dashboard");

        commandes.put("GET /login", new LoginCommande(utilisateurService));
        commandes.put("POST /login", new LoginCommande(utilisateurService));
        commandes.put("POST /logout", new LogoutCommande());

        commandes.put("GET /dashboard",
                new DashboardCommande(entrepriseService, offreService, candidatureService));

        commandes.put("GET /entreprises", new ListerEntreprises(entrepriseService));
        commandes.put("GET /entreprises/formulaire", new FormulaireEntreprise(entrepriseService));
        commandes.put("POST /entreprises/enregistrer", new EnregistrerEntreprise(entrepriseService));
        commandes.put("POST /entreprises/supprimer", new SupprimerEntreprise(entrepriseService));

        commandes.put("GET /offres", new ListerOffres(offreService));
        commandes.put("GET /offres/formulaire", new FormulaireOffre(offreService));
        commandes.put("POST /offres/enregistrer", new EnregistrerOffre(offreService));
        commandes.put("POST /offres/supprimer", new SupprimerOffre(offreService));

        commandes.put("GET /candidatures", new ListerCandidatures(candidatureService, offreService));
        commandes.put("POST /candidatures/postuler", new PostulerCommande(candidatureService));
        commandes.put("POST /candidatures/statut", new ChangerStatutCandidature(candidatureService));

        ctx.setAttribute("commandes", commandes);
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
    }
}