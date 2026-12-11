package ma.est.gestionstages.service;

import java.util.List;

import ma.est.gestionstages.model.Candidature;

public interface CandidatureService {

    String EN_ATTENTE = "En attente";
    String ACCEPTEE = "Accept\u00e9e";
    String REFUSEE = "Refus\u00e9e";

    void ajouter(Candidature candidature);

    // Regle metier : un etudiant ne postule qu'une fois a la meme offre
    void postuler(int utilisateurId, int offreId);

    void changerStatut(int id, String statut);

    List<Candidature> afficherTous();

    List<Candidature> afficherParUtilisateur(int utilisateurId);

    Candidature chercherParId(int id);

    void modifier(Candidature candidature);

    void supprimer(int id);
}