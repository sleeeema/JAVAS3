public class EtudiantRegulier extends Etudiant {
    private String section;
    private String niveau;

    public EtudiantRegulier(String nom, int anneeArrivee, double noteMoyenne, String section, String niveau) {
        super(nom, anneeArrivee, noteMoyenne);
        this.section = section;
        this.niveau = niveau;
    }

    public String getSection() { return section; }
    public String getNiveau() { return niveau; }

    @Override
    public String toString() {
        return "Etudiant regulier :\n" +
               "Nom : " + getNom() + "\n" +
               "Annee : " + getAnneeArrivee() + "\n" +
               "Section : " + section + "\n" +
               "Moyenne : " + getNoteMoyenne() + "\n";
    }
}