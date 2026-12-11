package ma.est.gestionstages.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import ma.est.gestionstages.config.DBConnection;
import ma.est.gestionstages.dao.EntrepriseDAO;
import ma.est.gestionstages.model.Entreprise;

public class EntrepriseDAOImpl implements EntrepriseDAO {

    @Override
    public void ajouter(Entreprise entreprise) {
        try {
            Connection cn = DBConnection.getConnection();

            String sql = "INSERT INTO entreprise (nom, adresse, secteur, email) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, entreprise.getNom());
            ps.setString(2, entreprise.getAdresse());
            ps.setString(3, entreprise.getSecteur());
            ps.setString(4, entreprise.getEmail());

            ps.executeUpdate();

            ps.close();
            cn.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public List<Entreprise> afficherTous() {
        List<Entreprise> liste = new ArrayList<Entreprise>();

        try {
            Connection cn = DBConnection.getConnection();

            String sql = "SELECT * FROM entreprise";

            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Entreprise e = new Entreprise();

                e.setId(rs.getInt("id"));
                e.setNom(rs.getString("nom"));
                e.setAdresse(rs.getString("adresse"));
                e.setSecteur(rs.getString("secteur"));
                e.setEmail(rs.getString("email"));

                liste.add(e);
            }

            rs.close();
            ps.close();
            cn.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return liste;
    }

    @Override
    public Entreprise chercherParId(int id) {
        Entreprise e = null;

        try {
            Connection cn = DBConnection.getConnection();

            String sql = "SELECT * FROM entreprise WHERE id = ?";

            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                e = new Entreprise();

                e.setId(rs.getInt("id"));
                e.setNom(rs.getString("nom"));
                e.setAdresse(rs.getString("adresse"));
                e.setSecteur(rs.getString("secteur"));
                e.setEmail(rs.getString("email"));
            }

            rs.close();
            ps.close();
            cn.close();

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

        return e;
    }

    @Override
    public void modifier(Entreprise entreprise) {
        try {
            Connection cn = DBConnection.getConnection();

            String sql = "UPDATE entreprise SET nom = ?, adresse = ?, secteur = ?, email = ? WHERE id = ?";

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, entreprise.getNom());
            ps.setString(2, entreprise.getAdresse());
            ps.setString(3, entreprise.getSecteur());
            ps.setString(4, entreprise.getEmail());
            ps.setInt(5, entreprise.getId());

            ps.executeUpdate();

            ps.close();
            cn.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void supprimer(int id) {
        try {
            Connection cn = DBConnection.getConnection();

            String sql = "DELETE FROM entreprise WHERE id = ?";

            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();

            ps.close();
            cn.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
