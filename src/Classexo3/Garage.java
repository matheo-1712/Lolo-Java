package Classexo3;

import java.util.ArrayList;

public class Garage extends Agence {
    private int nbMecano;
    private ArrayList<Bureau> bureaux;

    public Garage(String nom, String telephone, int nbAdministratifs, String commentaires, int nbMecano, ArrayList<Bureau> bureaux) {
        super(nom, telephone, nbAdministratifs, commentaires);
        this.nbMecano = nbMecano;
        this.bureaux = new ArrayList<Bureau>(bureaux);
    }

    public Garage(){
        super();
        this.nbMecano = 0;
    }

    public int taillePersonnelNonAdministratif(){
        return this.nbMecano;
    }

    @Override
    public int taillePersonnel(){
        return this.nbMecano + super.taillePersonnel();
    }

    private void ajouterBureau(Bureau b){
        this.bureaux.add(b);
    }

    private void retirerBureau(Bureau b){
        this.bureaux.remove(b);
    }

    public int nbMecanicien() {
        return this.nbMecano;
    }
}
