public class EtudiantEchange extends Etudiant {
    private String nomUniversiteOrigine;
    private String section;

    public EtudiantEchange(String nom, int anneeArrivee, double noteMoyenne, String nomUniversiteOrigine ,String section) {
        super(nom, anneeArrivee, noteMoyenne);
        this.nomUniversiteOrigine = nomUniversiteOrigine;
        this.section = section;
    }

    public String getNomUniversiteOrigine() { return nomUniversiteOrigine; }
    public String getSection() { return section; }


    @Override
    public String toString() {
        return "Etudiant transfere :\n" + 
               "Nom : " + getNom() + "\n" +
               "Annee : " + getAnneeArrivee() + "\n" +
               "Section : " + section +"\n" +
               "Uni d'origine : " + nomUniversiteOrigine + "\n";
    }
}