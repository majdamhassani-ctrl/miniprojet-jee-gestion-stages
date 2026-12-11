package ma.est.gestionstages.dao;

// Exception non vérifiée : on traduit SQLException (vérifiée) en une exception de l'application
public class AccesDonneesException extends RuntimeException {

    public AccesDonneesException(String message, Throwable cause) {
        super(message, cause);
    }
}