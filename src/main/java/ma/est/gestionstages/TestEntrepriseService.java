package ma.est.gestionstages;

import java.util.List;

import ma.est.gestionstages.model.Entreprise;
import ma.est.gestionstages.service.EntrepriseService;
import ma.est.gestionstages.service.impl.EntrepriseServiceImpl;

public class TestEntrepriseService {

    public static void main(String[] args) {

        EntrepriseService service = new EntrepriseServiceImpl();

        List<Entreprise> liste = service.afficherTous();

        for (Entreprise e : liste) {
            System.out.println("Nom : " + e.getNom());
            System.out.println("Adresse : " + e.getAdresse());
            System.out.println("Email : " + e.getEmail());
            System.out.println("-------------------");
        }
    }
}
