public class Lettre extends Courrier {
    private String format;

    public Lettre(double poids, boolean express, String adresse, String format) {
        super(poids, express, adresse);
        this.format = format;
    }

    @Override
    protected double calculerTarifNormal() {
        double tarifBase;
        if (format.equalsIgnoreCase("A4")) {
            tarifBase = 2.50;
        } else {
            tarifBase = 3.50;
        }

        double poidsKilo = poids / 1000.0;
        return tarifBase + (1.0 * poidsKilo);
    }

    @Override
    public String toString() {
        return "Lettre\n" + super.toString() + "\n   Format : " + format;
    }
}