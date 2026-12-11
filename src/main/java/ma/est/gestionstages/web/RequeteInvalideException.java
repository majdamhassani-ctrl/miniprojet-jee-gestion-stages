package ma.est.gestionstages.web;

// Paramètre absent ou invalide : FrontServlet répond 400
public class RequeteInvalideException extends RuntimeException {

    public RequeteInvalideException(String message) {
        super(message);
    }
}