package ma.est.gestionstages.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Patron Commande : une page = une classe.
// Retourne le nom de la vue ("login") ou "redirect:/app/dashboard".
public interface Commande {

    String executer(HttpServletRequest req, HttpServletResponse resp) throws Exception;
}