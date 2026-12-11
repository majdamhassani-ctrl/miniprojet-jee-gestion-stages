package ma.est.gestionstages.dao;

import java.util.List;
import ma.est.gestionstages.model.Offre;

public interface OffreDAO {

    void ajouter(Offre offre);

    List<Offre> afficherTous();

    Offre chercherParId(int id);

    void modifier(Offre offre);

    void supprimer(int id);
}
