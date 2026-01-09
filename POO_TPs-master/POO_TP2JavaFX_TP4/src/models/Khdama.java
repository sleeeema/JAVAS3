package models;

public abstract class Khdama extends Employe {
    protected double chiffreAffaire;

    public Khdama(String prenom, String nom, int age, String date, double chiffreAffaire) {
        super(prenom, nom, age, date);
        this.chiffreAffaire = chiffreAffaire;
    }
}