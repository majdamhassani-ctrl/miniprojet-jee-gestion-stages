package ma.est.gestionstages.service.impl;

import ma.est.gestionstages.dao.UtilisateurDAO;
import ma.est.gestionstages.dao.impl.UtilisateurDAOImpl;
import ma.est.gestionstages.model.Utilisateur;
import ma.est.gestionstages.service.UtilisateurService;

public class UtilisateurServiceImpl implements UtilisateurService {

    private UtilisateurDAO utilisateurDAO = new UtilisateurDAOImpl();

    @Override
    public Utilisateur authentifier(String email, String motDePasse) {

        if (email == null || email.isBlank() || motDePasse == null) {
            return null;
        }

        Utilisateur u = utilisateurDAO.chercherParEmail(email);

        if (u != null && motDePasse.equals(u.getMotDePasse())) {
            return u;
        }

        return null;
    }
}