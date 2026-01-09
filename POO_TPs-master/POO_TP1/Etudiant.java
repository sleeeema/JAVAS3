public abstract class Etudiant extends ESTien {
    private double noteMoyenne;

    public Etudiant(String nom, int anneeArrivee, double noteMoyenne) {
        super(nom, anneeArrivee);
        this.noteMoyenne = noteMoyenne;
    }

    public double getNoteMoyenne() { return noteMoyenne; }
    public void setNoteMoyenne(double noteMoyenne) { this.noteMoyenne = noteMoyenne; }

    @Override
    public String toString() {
        return "Moyenne : " + getNoteMoyenne();
    }
}