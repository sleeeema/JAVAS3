public class Enseignant extends Personnel {
    private String sectionEnseignee;

    public Enseignant(String nom, int anneeArrivee, String laboratoire, double salaire, String sectionEnseignee) {
        super(nom, anneeArrivee, laboratoire, salaire);
        this.sectionEnseignee = sectionEnseignee;
    }

    public String getSectionEnseignee() { 
        return sectionEnseignee; 
    }

    @Override
    public String toString() {
        return "Enseignant :\n" +
               "Nom : " + getNom() + "\n" +
               "Annee : " + getAnneeArrivee() + "\n" +
               "Laboratoire : " + getLaboratoire() + "\n" +
               "Salaire : " + (int)getSalaire() + "\n" +
               "Section d'enseignement:" + sectionEnseignee + "\n";
    }
}