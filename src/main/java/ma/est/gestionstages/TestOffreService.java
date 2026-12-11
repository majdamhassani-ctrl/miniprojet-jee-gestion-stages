package ma.est.gestionstages;

import java.util.List;

import ma.est.gestionstages.model.Offre;
import ma.est.gestionstages.service.OffreService;
import ma.est.gestionstages.service.impl.OffreServiceImpl;

public class TestOffreService {

    public static void main(String[] args) {

        OffreService service = new OffreServiceImpl();

        List<Offre> liste = service.afficherTous();

        for (Offre o : liste) {
            System.out.println("Titre : " + o.getTitre());
            System.out.println("Description : " + o.getDescription());
            System.out.println("Date limite : " + o.getDateLimite());
            System.out.println("Entreprise ID : " + o.getEntrepriseId());
            System.out.println("-------------------");
        }
    }
}
