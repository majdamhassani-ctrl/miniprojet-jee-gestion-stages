package ma.est.gestionstages.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ma.est.gestionstages.config.DBConnection;
import ma.est.gestionstages.dao.AccesDonneesException;
import ma.est.gestionstages.dao.CandidatureDAO;
import ma.est.gestionstages.model.Candidature;

public class CandidatureDAOImpl implements CandidatureDAO {

    private Candidature lire(ResultSet rs) throws SQLException {
        Candidature c = new Candidature();
        c.setId(rs.getInt("id"));
        c.setUtilisateurId(rs.getInt("utilisateur_id"));
        c.setOffreId(rs.getInt("offre_id"));
        c.setDateCandidature(rs.getDate("date_candidature"));
        c.setStatut(rs.getString("statut"));
        return c;
    }

    @Override
    public void ajouter(Candidature candidature) {
        String sql = "INSERT INTO candidature (utilisateur_id, offre_id, date_candidature, statut) VALUES (?, ?, ?, ?)";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, candidature.getUtilisateurId());
            ps.setInt(2, candidature.getOffreId());
            ps.setDate(3, candidature.getDateCandidature());
            ps.setString(4, candidature.getStatut());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesDonneesException("Ajout de la candidature impossible", e);
        }
    }

    @Override
    public List<Candidature> afficherTous() {
        List<Candidature> liste = new ArrayList<>();
        String sql = "SELECT * FROM candidature ORDER BY id DESC";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                liste.add(lire(rs));
            }
        } catch (SQLException e) {
            throw new AccesDonneesException("Lecture des candidatures impossible", e);
        }
        return liste;
    }

    @Override
    public List<Candidature> afficherParUtilisateur(int utilisateurId) {
        List<Candidature> liste = new ArrayList<>();
        String sql = "SELECT * FROM candidature WHERE utilisateur_id = ? ORDER BY id DESC";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, utilisateurId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(lire(rs));
                }
            }
        } catch (SQLException e) {
            throw new AccesDonneesException("Lecture des candidatures de l'utilisateur impossible", e);
        }
        return liste;
    }

    @Override
    public Candidature chercherParId(int id) {
        String sql = "SELECT * FROM candidature WHERE id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? lire(rs) : null;
            }
        } catch (SQLException e) {
            throw new AccesDonneesException("Recherche de la candidature impossible", e);
        }
    }

    @Override
    public boolean existe(int utilisateurId, int offreId) {
        String sql = "SELECT 1 FROM candidature WHERE utilisateur_id = ? AND offre_id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, utilisateurId);
            ps.setInt(2, offreId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new AccesDonneesException("Verification de la candidature impossible", e);
        }
    }

    @Override
    public void modifier(Candidature candidature) {
        String sql = "UPDATE candidature SET utilisateur_id = ?, offre_id = ?, date_candidature = ?, statut = ? WHERE id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, candidature.getUtilisateurId());
            ps.setInt(2, candidature.getOffreId());
            ps.setDate(3, candidature.getDateCandidature());
            ps.setString(4, candidature.getStatut());
            ps.setInt(5, candidature.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesDonneesException("Modification de la candidature impossible", e);
        }
    }

    @Override
    public void modifierStatut(int id, String statut) {
        String sql = "UPDATE candidature SET statut = ? WHERE id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, statut);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesDonneesException("Changement de statut impossible", e);
        }
    }

    @Override
    public void supprimer(int id) {
        String sql = "DELETE FROM candidature WHERE id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesDonneesException("Suppression de la candidature impossible", e);
        }
    }
}