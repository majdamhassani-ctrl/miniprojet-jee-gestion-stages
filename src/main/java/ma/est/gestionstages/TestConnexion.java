package ma.est.gestionstages;

import java.sql.Connection;
import ma.est.gestionstages.config.DBConnection;

public class TestConnexion {

    public static void main(String[] args) {

        Connection connection = DBConnection.getConnection();

        if (connection != null) {
            System.out.println("Connexion réussie !");
        } else {
            System.out.println("Connexion échouée !");
        }
    }
}
