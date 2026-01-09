public class Secretaire extends Personnel {

    public Secretaire(String nom, int anneeArrivee, String laboratoire, double salaire) {
        super(nom, anneeArrivee, laboratoire, salaire);
    }

    @Override
    public String toString() {
        return "Secretaire :\n" + super.toString() + "\n";
    }
}