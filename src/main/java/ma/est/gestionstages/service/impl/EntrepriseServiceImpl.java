package ma.est.gestionstages.service.impl;

import java.util.List;

import ma.est.gestionstages.dao.EntrepriseDAO;
import ma.est.gestionstages.dao.impl.EntrepriseDAOImpl;
import ma.est.gestionstages.model.Entreprise;
import ma.est.gestionstages.service.EntrepriseService;
import ma.est.gestionstages.service.ValidationException;

public class EntrepriseServiceImpl implements EntrepriseService {

    private EntrepriseDAO entrepriseDAO = new EntrepriseDAOImpl();

    // Les règles métier sont ici, pas dans la servlet ni dans la JSP
    private void verifier(Entreprise e) {
        if (e.getNom() == null || e.getNom().isBlank()) {
            throw new ValidationException("Le nom de l'entreprise est obligatoire.");
        }
        if (e.getEmail() != null && !e.getEmail().isBlank() && !e.getEmail().contains("@")) {
            throw new ValidationException("L'adresse e-mail n'est pas valide.");
        }
    }

    @Override
    public void ajouter(Entreprise entreprise) {
        verifier(entreprise);
        entrepriseDAO.ajouter(entreprise);
    }

    @Override
    public List<Entreprise> afficherTous() {
        return entrepriseDAO.afficherTous();
    }

    @Override
    public Entreprise chercherParId(int id) {
        return entrepriseDAO.chercherParId(id);
    }

    @Override
    public void modifier(Entreprise entreprise) {
        verifier(entreprise);
        entrepriseDAO.modifier(entreprise);
    }

    @Override
    public void supprimer(int id) {
        entrepriseDAO.supprimer(id);
    }
}