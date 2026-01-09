public abstract class ESTien {
    private String nom;
    private int anneeArrivee;

    public ESTien(String nom, int anneeArrivee) {
        this.nom = nom;
        this.anneeArrivee = anneeArrivee;
    }

    public String getNom() { return nom; }
    public int getAnneeArrivee() { return anneeArrivee; }

    @Override
    public String toString() {
        return "Nom : " + nom + "\nAnnee : " + anneeArrivee;
    }
}