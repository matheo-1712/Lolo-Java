package Classexo3;

import java.util.ArrayList;

public class Bureau extends Agence{
    private int nbCommerciaux;
    private ArrayList<Garage> garages;

    public Bureau(String nom, String telephone, int nbAdministratifs, String commentaires, int nbCommerciaux, ArrayList<Garage> garages) {
        super(nom, telephone, nbAdministratifs, commentaires);
        this.nbCommerciaux = nbCommerciaux;
        this.garages = new ArrayList<>(garages);
    }

    public Bureau(){
        super();
        this.nbCommerciaux = 0;
        this.garages = new ArrayList<>();
    }

    @Override
    public int taillePersonnel(){
        return this.nbCommerciaux + super.taillePersonnel();
    }

    public int taillePersonnelNonAdministratif(){
        return this.nbCommerciaux;
    }

    private void ajouterGarage(Garage g){
        // Si le bureau possède déjà 4 garages on ne peut pas en ajouter un nouveau
        if ( this.garages.size() >= 4) {
            System.out.println("Impossible d'ajouter un nouveau garage, le bureau en possède déjà 4.");
            return;
        }
        this.garages.add(g);
    }

    private void retirerGarage(Garage g){
        this.garages.remove(g);
    }

    private int nbGarages(){
        return this.garages.size();
    }
}
