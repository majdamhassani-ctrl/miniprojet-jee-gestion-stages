package ma.est.gestionstages.service;

import java.util.List;
import ma.est.gestionstages.model.Offre;

public interface OffreService {

    void enregistrer(Offre offre);

    List<Offre> afficherTous();

    Offre chercherParId(int id);

    void modifier(Offre offre);

    void supprimer(int id);
}