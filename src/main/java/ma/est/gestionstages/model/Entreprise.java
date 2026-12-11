package ma.est.gestionstages.model;

public class Entreprise {

    private int id;
    private String nom;
    private String adresse;
    private String secteur;
    private String email;

    public Entreprise() {
    }

    public Entreprise(int id, String nom, String adresse, String secteur, String email) {
        this.id = id;
        this.nom = nom;
        this.adresse = adresse;
        this.secteur = secteur;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getSecteur() {
        return secteur;
    }

    public void setSecteur(String secteur) {
        this.secteur = secteur;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
