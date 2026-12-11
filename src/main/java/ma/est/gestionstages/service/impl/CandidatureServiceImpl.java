package ma.est.gestionstages.service.impl;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import ma.est.gestionstages.dao.CandidatureDAO;
import ma.est.gestionstages.dao.OffreDAO;
import ma.est.gestionstages.dao.impl.CandidatureDAOImpl;
import ma.est.gestionstages.dao.impl.OffreDAOImpl;
import ma.est.gestionstages.model.Candidature;
import ma.est.gestionstages.model.Offre;
import ma.est.gestionstages.service.CandidatureService;
import ma.est.gestionstages.service.ValidationException;

public class CandidatureServiceImpl implements CandidatureService {

    private final CandidatureDAO candidatureDAO;
    private final OffreDAO offreDAO;

    // Constructeur utilise par Demarrage (principe D : les dependances arrivent de l'exterieur)
    public CandidatureServiceImpl(CandidatureDAO candidatureDAO, OffreDAO offreDAO) {
        this.candidatureDAO = candidatureDAO;
        this.offreDAO = offreDAO;
    }

    // Constructeur par defaut : garde les tests (TestCandidatureService) et Demarrage actuel compilables
    public CandidatureServiceImpl() {
        this(new CandidatureDAOImpl(), new OffreDAOImpl());
    }

    @Override
    public void ajouter(Candidature candidature) {
        candidatureDAO.ajouter(candidature);
    }

    @Override
    public void postuler(int utilisateurId, int offreId) {
        Offre offre = offreDAO.chercherParId(offreId);
        if (offre == null) {
            throw new ValidationException("Cette offre n'existe pas.");
        }
        // Regle supplementaire : on ne postule pas apres la date limite
        if (offre.getDateLimite() != null && offre.getDateLimite().toLocalDate().isBefore(LocalDate.now())) {
            throw new ValidationException("La date limite de cette offre est depassee.");
        }
        // Regle obligatoire du sujet : une seule candidature par offre et par etudiant
        if (candidatureDAO.existe(utilisateurId, offreId)) {
            throw new ValidationException("Vous avez deja postule a cette offre.");
        }
        Candidature c = new Candidature();
        c.setUtilisateurId(utilisateurId);
        c.setOffreId(offreId);
        c.setDateCandidature(Date.valueOf(LocalDate.now()));
        c.setStatut(EN_ATTENTE);
        candidatureDAO.ajouter(c);
    }

    @Override
    public void changerStatut(int id, String statut) {
        if (!ACCEPTEE.equals(statut) && !REFUSEE.equals(statut) && !EN_ATTENTE.equals(statut)) {
            throw new ValidationException("Statut invalide.");
        }
        if (candidatureDAO.chercherParId(id) == null) {
            throw new ValidationException("Cette candidature n'existe pas.");
        }
        candidatureDAO.modifierStatut(id, statut);
    }

    @Override
    public List<Candidature> afficherTous() {
        return candidatureDAO.afficherTous();
    }

    @Override
    public List<Candidature> afficherParUtilisateur(int utilisateurId) {
        return candidatureDAO.afficherParUtilisateur(utilisateurId);
    }

    @Override
    public Candidature chercherParId(int id) {
        return candidatureDAO.chercherParId(id);
    }

    @Override
    public void modifier(Candidature candidature) {
        candidatureDAO.modifier(candidature);
    }

    @Override
    public void supprimer(int id) {
        candidatureDAO.supprimer(id);
    }
}