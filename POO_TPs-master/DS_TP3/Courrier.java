public abstract class Courrier {
    protected double poids;
    protected boolean express;
    protected String adresse;

    public Courrier(double poids, boolean express, String adresse) {
        this.poids = poids;
        this.express = express;
        this.adresse = adresse;
    }

    protected abstract double calculerTarifNormal();
    public double getPrix() {
        if (!estValide()) {
            return 0.0;
        }
        
        double total = calculerTarifNormal();
        
        if (express) {
            total *= 2;
        }
        return total;
    }

    public boolean estValide() {
        return adresse != null && !adresse.isEmpty();
    }

    @Override
    public String toString() {
        String validite = estValide() ? "" : "(Courrier invalide)\n";
        String strExpress = express ? "oui" : "non";
        
        return validite +
               "   Poids : " + poids + " grammes\n" +
               "   Express : " + strExpress + "\n" +
               "   Destination : " + adresse + "\n" +
               "   Prix : " + getPrix() + " Dhs";
    }
}