public class Poste {
    public static void main(String[] args) {
        Boite boite = new Boite();

        Courrier lettre1 = new Lettre(200, true, "Avenue Hassan II, Rabat", "A3");
        
        Courrier pub1 = new Publicite(3000, false, ""); 
        
        Courrier colis1 = new Colis(5000, true, "Marrakech", 30); 
        Courrier colisInvalid = new Colis(5000, true, "Tanger", 60);

        boite.ajouterCourrier(lettre1);
        boite.ajouterCourrier(pub1);
        boite.ajouterCourrier(colis1);
        boite.ajouterCourrier(colisInvalid);

        System.out.println("Le montant total de timbrage est de " + boite.timbrer() + " Dhs");
        System.out.println("La boite contient " + boite.courriersInvalides() + " courriers invalides");
        System.out.println("\n--- Détails ---");
        boite.afficher();
        
        try {
            System.out.println("Tentative de récupération du courrier 99...");
            boite.getCourrier(99);
        } catch (CourrierInexistantException e) {
            System.out.println("Exception attrapée : " + e.getMessage());
        }
    }
}