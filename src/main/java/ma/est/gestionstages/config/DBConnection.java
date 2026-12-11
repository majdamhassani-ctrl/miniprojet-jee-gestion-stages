package ma.est.gestionstages.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {
        Connection connection = null;

        try {
            // charge le pilote MySQL (nécessaire dans Tomcat)
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gestionstages",
                "root",
                "0000"
            );
        } catch (ClassNotFoundException e) {
            System.out.println("Pilote MySQL introuvable : " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Erreur de connexion : " + e.getMessage());
        }

        return connection;
    }
}