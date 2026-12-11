package ma.est.gestionstages.model;

import java.sql.Date;

public class Candidature {

    private int id;
    private int utilisateurId;
    private int offreId;
    private Date dateCandidature;
    private String statut;

    public Candidature() {
    }

    public Candidature(int id, int utilisateurId, int offreId, Date dateCandidature, String statut) {
        this.id = id;
        this.utilisateurId = utilisateurId;
        this.offreId = offreId;
        this.dateCandidature = dateCandidature;
        this.statut = statut;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(int utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public int getOffreId() {
        return offreId;
    }

    public void setOffreId(int offreId) {
        this.offreId = offreId;
    }

    public Date getDateCandidature() {
        return dateCandidature;
    }

    public void setDateCandidature(Date dateCandidature) {
        this.dateCandidature = dateCandidature;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
