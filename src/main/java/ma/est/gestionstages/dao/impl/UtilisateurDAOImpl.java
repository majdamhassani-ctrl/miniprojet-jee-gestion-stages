package ma.est.gestionstages.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ma.est.gestionstages.config.DBConnection;
import ma.est.gestionstages.dao.UtilisateurDAO;
import ma.est.gestionstages.model.Utilisateur;

public class UtilisateurDAOImpl implements UtilisateurDAO {

    @Override
    public Utilisateur chercherParEmail(String email) {

        Utilisateur utilisateur = null;

        String sql = "SELECT * FROM utilisateur WHERE email = ?";

        try (Connection cn = DBConnection.getConnection()) {

            if (cn == null) {
                System.out.println("Connexion à la base de données impossible !");
                return null;
            }

            try (PreparedStatement ps = cn.prepareStatement(sql)) {

                ps.setString(1, email);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        utilisateur = new Utilisateur();

                        utilisateur.setId(rs.getInt("id"));
                        utilisateur.setNom(rs.getString("nom"));
                        utilisateur.setEmail(rs.getString("email"));
                        utilisateur.setMotDePasse(rs.getString("mot_de_passe"));
                        utilisateur.setRole(rs.getString("role"));
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur DAO : " + e.getMessage());
        }

        return utilisateur;
    }
}