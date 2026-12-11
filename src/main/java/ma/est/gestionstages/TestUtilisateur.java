package ma.est.gestionstages;

import ma.est.gestionstages.dao.impl.UtilisateurDAOImpl;
import ma.est.gestionstages.model.Utilisateur;

public class TestUtilisateur {

    public static void main(String[] args) {

        UtilisateurDAOImpl dao = new UtilisateurDAOImpl();

        Utilisateur u = dao.chercherParEmail("majdamhassani@gmail.com");

        if (u != null) {

            System.out.println("Utilisateur trouvé !");
            System.out.println("Nom : " + u.getNom());
            System.out.println("Email : " + u.getEmail());
            System.out.println("Mot de passe : " + u.getMotDePasse());
            System.out.println("Role : " + u.getRole());

        } else {

            System.out.println("Utilisateur non trouvé !");
        }
    }
}