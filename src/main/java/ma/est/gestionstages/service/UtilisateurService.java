package ma.est.gestionstages.service;

import ma.est.gestionstages.model.Utilisateur;

public interface UtilisateurService {

    // retourne l'utilisateur si email + mot de passe corrects, sinon null
    Utilisateur authentifier(String email, String motDePasse);
}