package ma.est.gestionstages.dao;

import ma.est.gestionstages.model.Utilisateur;

public interface UtilisateurDAO {

    Utilisateur chercherParEmail(String email);

}