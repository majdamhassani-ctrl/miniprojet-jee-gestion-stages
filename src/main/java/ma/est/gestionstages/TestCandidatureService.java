package ma.est.gestionstages;

import java.util.List;
import ma.est.gestionstages.model.Candidature;
import ma.est.gestionstages.service.CandidatureService;
import ma.est.gestionstages.service.impl.CandidatureServiceImpl;

public class TestCandidatureService {

    public static void main(String[] args) {

        CandidatureService service = new CandidatureServiceImpl();

        List<Candidature> liste = service.afficherTous();

        for (Candidature c : liste) {
            System.out.println("ID : " + c.getId());
            System.out.println("Utilisateur ID : " + c.getUtilisateurId());
            System.out.println("Offre ID : " + c.getOffreId());
            System.out.println("Date : " + c.getDateCandidature());
            System.out.println("Statut : " + c.getStatut());
            System.out.println("-------------------");
        }
    }
}