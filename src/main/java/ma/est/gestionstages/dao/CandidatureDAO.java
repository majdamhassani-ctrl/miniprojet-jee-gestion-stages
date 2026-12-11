package ma.est.gestionstages.dao;

import java.util.List;

import ma.est.gestionstages.model.Candidature;

public interface CandidatureDAO {

    void ajouter(Candidature candidature);

    List<Candidature> afficherTous();

    List<Candidature> afficherParUtilisateur(int utilisateurId);

    Candidature chercherParId(int id);

    boolean existe(int utilisateurId, int offreId);

    void modifier(Candidature candidature);

    void modifierStatut(int id, String statut);

    void supprimer(int id);
}