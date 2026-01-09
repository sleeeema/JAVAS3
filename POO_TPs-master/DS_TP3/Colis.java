public class Colis extends Courrier {
    private double volume;

    public Colis(double poids, boolean express, String adresse, double volume) {
        super(poids, express, adresse);
        this.volume = volume;
    }

    @Override
    protected double calculerTarifNormal() {
        double poidsKilo = poids / 1000.0;
        return (0.25 * volume) + (1.0 * poidsKilo);
    }

    @Override
    public boolean estValide() {
        return super.estValide() && volume <= 50;
    }

    @Override
    public String toString() {
        return "Colis\n" + super.toString() + "\n   Volume: " + volume + " litres";
    }
}