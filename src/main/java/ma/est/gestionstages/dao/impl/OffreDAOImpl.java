
package ma.est.gestionstages.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import ma.est.gestionstages.config.DBConnection;
import ma.est.gestionstages.dao.OffreDAO;
import ma.est.gestionstages.model.Offre;

public class OffreDAOImpl implements OffreDAO {

    @Override
    public void ajouter(Offre offre) {
        String sql = "INSERT INTO offre (titre, description, date_limite, entreprise_id) VALUES (?, ?, ?, ?)";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, offre.getTitre());
            ps.setString(2, offre.getDescription());
            ps.setDate(3, offre.getDateLimite());
            ps.setInt(4, offre.getEntrepriseId());

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'ajout de l'offre : " + e.getMessage(), e);
        }
    }

    @Override
    public List<Offre> afficherTous() {
        List<Offre> liste = new ArrayList<>();
        String sql = "SELECT * FROM offre";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Offre o = new Offre();

                o.setId(rs.getInt("id"));
                o.setTitre(rs.getString("titre"));
                o.setDescription(rs.getString("description"));
                o.setDateLimite(rs.getDate("date_limite"));
                o.setEntrepriseId(rs.getInt("entreprise_id"));

                liste.add(o);
            }

        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'affichage des offres : " + e.getMessage(), e);
        }

        return liste;
    }

    @Override
    public Offre chercherParId(int id) {
        Offre o = null;
        String sql = "SELECT * FROM offre WHERE id = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    o = new Offre();

                    o.setId(rs.getInt("id"));
                    o.setTitre(rs.getString("titre"));
                    o.setDescription(rs.getString("description"));
                    o.setDateLimite(rs.getDate("date_limite"));
                    o.setEntrepriseId(rs.getInt("entreprise_id"));
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la recherche de l'offre : " + e.getMessage(), e);
        }

        return o;
    }

    @Override
    public void modifier(Offre offre) {
        String sql = "UPDATE offre SET titre = ?, description = ?, date_limite = ?, entreprise_id = ? WHERE id = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, offre.getTitre());
            ps.setString(2, offre.getDescription());
            ps.setDate(3, offre.getDateLimite());
            ps.setInt(4, offre.getEntrepriseId());
            ps.setInt(5, offre.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la modification de l'offre : " + e.getMessage(), e);
        }
    }

    @Override
    public void supprimer(int id) {
        String sql = "DELETE FROM offre WHERE id = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la suppression de l'offre : " + e.getMessage(), e);
        }
    }
}
