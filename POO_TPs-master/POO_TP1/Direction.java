import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class Direction {

    private List<ESTien> estiens;

    public Direction() {
        this.estiens = new ArrayList<>();
    }

    public void ajouterESTien(ESTien estien) {
        this.estiens.add(estien);
    }

    public void afficherTousLesESTiens() {
        System.out.println("Liste des ESTiens :");
        for (ESTien e : estiens) {
            System.out.print(e.toString());
        }
        
    }

    public void afficherStatistiques() {
        int nbEtudiants = 0;
        int nbTotal = estiens.size();

        for (ESTien e : estiens) {
            if (e instanceof Etudiant) {
                nbEtudiants++;
            }
        }
        
        System.out.println("Parmi les " + nbTotal + " ESTiens, " + nbEtudiants + " sont des etudiants.");
    }

    public void afficherAnneeMoyennePresence() {
        int anneeActuelle = 2020; 
        int sommeAnnees = 0;
        int nbPersonnes = estiens.size();

        if (nbPersonnes == 0) {
            return;
        }

        for (ESTien e : estiens) {
            sommeAnnees += (anneeActuelle - e.getAnneeArrivee());
        }

        double moyenne = (double) sommeAnnees / nbPersonnes;
        
        System.out.printf("Ils sont a l'EST depuis en moyenne %.1fans\n", moyenne);
    }

    public static void main(String[] args) {
        Direction gestionEST = new Direction();
        
        gestionEST.ajouterESTien(new EtudiantRegulier("Mohammed Nouri", 2013, 16.36, "S1GID", "Annee 2019"));
        gestionEST.ajouterESTien(new EtudiantRegulier("Chaimae Mhisar", 2011, 12.5, "S2GI", "Annee 2014"));
        gestionEST.ajouterESTien(new EtudiantEchange("Bjorn Borgue", 2012, 13.5, "KTH","S1Meca"));
        gestionEST.ajouterESTien(new Enseignant("Abdellah Moslih", 1998, "LABSSIS", 30000, "S1PQ"));
        gestionEST.ajouterESTien(new Secretaire("Najat Tahiri", 2005, "LABSSIS", 5000));

        gestionEST.afficherStatistiques();
        gestionEST.afficherAnneeMoyennePresence();
        gestionEST.afficherTousLesESTiens();
    }
}