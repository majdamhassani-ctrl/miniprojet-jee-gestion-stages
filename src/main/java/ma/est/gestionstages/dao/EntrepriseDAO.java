package ma.est.gestionstages.dao;

import java.util.List;
import ma.est.gestionstages.model.Entreprise;

public interface EntrepriseDAO {

    void ajouter(Entreprise entreprise);

    List<Entreprise> afficherTous();

    Entreprise chercherParId(int id);

    void modifier(Entreprise entreprise);

    void supprimer(int id);
}
