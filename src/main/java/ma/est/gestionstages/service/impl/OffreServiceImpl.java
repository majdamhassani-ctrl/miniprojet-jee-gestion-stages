package ma.est.gestionstages.service.impl;

import java.util.List;

import ma.est.gestionstages.dao.OffreDAO;
import ma.est.gestionstages.dao.impl.OffreDAOImpl;
import ma.est.gestionstages.model.Offre;
import ma.est.gestionstages.service.OffreService;

public class OffreServiceImpl implements OffreService {

    private OffreDAO dao = new OffreDAOImpl();

    @Override
    public void enregistrer(Offre offre) {
        dao.ajouter(offre);
    }

    @Override
    public List<Offre> afficherTous() {
        return dao.afficherTous();
    }

    @Override
    public Offre chercherParId(int id) {
        return dao.chercherParId(id);
    }

    @Override
    public void modifier(Offre offre) {
        dao.modifier(offre);
    }

    @Override
    public void supprimer(int id) {
        dao.supprimer(id);
    }
}