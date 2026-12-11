package ma.est.gestionstages.service;

// Erreur métier : la saisie ne respecte pas les règles
public class ValidationException extends RuntimeException {

    public ValidationException(String message) {
        super(message);
    }
}