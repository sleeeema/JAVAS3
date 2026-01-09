public abstract class Personnel extends ESTien {
    private String laboratoire;
    private double salaire;

    public Personnel(String nom, int anneeArrivee, String laboratoire, double salaire) {
        super(nom, anneeArrivee);
        this.laboratoire = laboratoire;
        this.salaire = salaire;
    }

    public String getLaboratoire() { return laboratoire; }
    public double getSalaire() { return salaire; }

    @Override
    public String toString() {
        return super.toString() + "\nLaboratoire : " + laboratoire + "\nSalaire : " + salaire;
    }
}