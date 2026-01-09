import java.util.ArrayList;

public class Boite {
    private ArrayList<Courrier> courriers;

    public Boite() {
        this.courriers = new ArrayList<>();
    }

    public void ajouterCourrier(Courrier c) {
        courriers.add(c);
    }

    public double timbrer() {
        double montantTotal = 0;
        for (Courrier c : courriers) {
            if (c.estValide()) {
                montantTotal += c.getPrix();
            }
        }
        return montantTotal;
    }

    public int courriersInvalides() {
        int count = 0;
        for (Courrier c : courriers) {
            if (!c.estValide()) {
                count++;
            }
        }
        return count; 
    }

    public void afficher() {
        for (Courrier c : courriers) {
            System.out.println(c.toString());
        }
    }
    
    public Courrier getCourrier(int index) throws CourrierInexistantException {
        if (index < 0 || index >= courriers.size()) {
            throw new CourrierInexistantException("Aucun courrier a " + index);
        }
        return courriers.get(index);
    }
}