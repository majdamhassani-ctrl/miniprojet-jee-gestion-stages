package ma.est.gestionstages.web;

import java.io.Serializable;

// Petit objet immuable gardé en session (pas de mot de passe dedans)
public final class UtilisateurSession implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int id;
    private final String nom;
    private final String role;

    public UtilisateurSession(int id, String nom, String role) {
        this.id = id;
        this.nom = nom;
        this.role = role;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getRole() { return role; }
}