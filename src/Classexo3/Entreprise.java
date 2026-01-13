package Classexo3;

import java.util.Collection;

public class Entreprise {

    private Collection<Agence> agences;

    public Entreprise() {
        this.agences = agences;
    }

    public void ajouter(Agence agence) {
        this.agences.add(agence);
    }

    public int taillePersonnel() {
        int total = 0;
        for (Agence agence : agences) {
            total += agence.taillePersonnel();
        }
        return total;
    }

    public Agence rechercher(String nom) {
        for (Agence agence : agences) {
            if (agence.getNom() == nom) {
                return agence;
            }
        }
        return null;
    }


}
