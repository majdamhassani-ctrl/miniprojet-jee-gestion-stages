package ma.est.gestionstages.web;

import java.util.Map;
import java.util.Set;

public final class Droits {

    private static final Map<String, Set<String>> REGLES = Map.ofEntries(

        Map.entry("GET /entreprises", Set.of("ADMIN")),
        Map.entry("GET /entreprises/formulaire", Set.of("ADMIN")),
        Map.entry("POST /entreprises/enregistrer", Set.of("ADMIN")),
        Map.entry("POST /entreprises/supprimer", Set.of("ADMIN")),

        Map.entry("GET /offres/formulaire", Set.of("ADMIN")),
        Map.entry("POST /offres/enregistrer", Set.of("ADMIN")),
        Map.entry("POST /offres/supprimer", Set.of("ADMIN")),

        Map.entry("POST /candidatures/postuler", Set.of("ETUDIANT")),
        Map.entry("POST /candidatures/statut", Set.of("ADMIN"))
    );

    private Droits() {
    }

    // Une route absente de la table est ouverte à tout utilisateur connecté
    public static boolean autorise(String cle, String role) {
        Set<String> roles = REGLES.get(cle);
        return roles == null || roles.contains(role);
    }
}