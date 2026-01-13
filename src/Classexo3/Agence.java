package Classexo3;

public abstract class Agence extends Entreprise {
    private String nom;
    private String telephone;
    private int nbAdministratifs;
    private String commentaires;

    public Agence(String nom, String telephone, int nbAdministratifs, String commentaires) {
        this.nom = nom;
        this.telephone = telephone;
        this.nbAdministratifs = nbAdministratifs;
        this.commentaires = commentaires;
    }

    public Agence() {
        this.nom = "Inconnu";
        this.telephone = "Inconnu";
        this.nbAdministratifs = 0;
        this.commentaires = "Inconnu";
    }

    public String getNom() {
        return this.nom;
    }

    public int taillePersonnel() {
        return this.nbAdministratifs;
    }

    abstract public int taillePersonnelNonAdministratif();
}
