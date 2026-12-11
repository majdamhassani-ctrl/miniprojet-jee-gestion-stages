package ma.est.gestionstages.service;

import java.util.List;
import ma.est.gestionstages.model.Entreprise;

public interface EntrepriseService {

    void ajouter(Entreprise entreprise);

    List<Entreprise> afficherTous();

    Entreprise chercherParId(int id);

    void modifier(Entreprise entreprise);

    void supprimer(int id);
}
