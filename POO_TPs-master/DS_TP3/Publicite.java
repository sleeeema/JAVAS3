public class Publicite extends Courrier {

    public Publicite(double poids, boolean express, String adresse) {
        super(poids, express, adresse);
    }

    @Override
    protected double calculerTarifNormal() {
        double poidsKilo = poids / 1000.0;
        return 5.0 * poidsKilo;
    }

    @Override
    public String toString() {
        return "Publicite \n" + super.toString();
    }
}