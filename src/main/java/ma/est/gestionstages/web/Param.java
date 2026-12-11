package ma.est.gestionstages.web;

import jakarta.servlet.http.HttpServletRequest;

// Lecture robuste des paramètres
public final class Param {

    private Param() { }

    public static String texte(HttpServletRequest req, String nom) {
        String v = req.getParameter(nom);
        return (v == null || v.isBlank()) ? null : v.strip();
    }

    public static int entier(HttpServletRequest req, String nom, int defaut) {
        try {
            return Integer.parseInt(req.getParameter(nom));
        } catch (NumberFormatException e) {
            return defaut;
        }
    }

    public static int identifiant(HttpServletRequest req, String nom) {
        try {
            return Integer.parseInt(req.getParameter(nom));
        } catch (NumberFormatException e) {
            throw new RequeteInvalideException("Paramètre « " + nom + " » invalide");
        }
    }
}