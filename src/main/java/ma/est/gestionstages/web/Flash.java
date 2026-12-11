package ma.est.gestionstages.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

// Messages « flash » : survivent à la redirection (PRG) et s'affichent une seule fois
public final class Flash {

    private static final String SUCCES = "flash";
    private static final String ERREUR = "flashErreur";

    private Flash() { }

    public static void set(HttpServletRequest req, String message) {
        req.getSession().setAttribute(SUCCES, message);
    }

    public static void setErreur(HttpServletRequest req, String message) {
        req.getSession().setAttribute(ERREUR, message);
    }

    public static void exposer(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        if (session == null) {
            return;
        }
        for (String cle : new String[] { SUCCES, ERREUR }) {
            if (session.getAttribute(cle) != null) {
                req.setAttribute(cle, session.getAttribute(cle));
                session.removeAttribute(cle);
            }
        }
    }
}