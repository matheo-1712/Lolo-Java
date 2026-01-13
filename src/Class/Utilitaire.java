package Class;

class Utilitaire extends Vehicule {
    int volume;

    protected Utilitaire(String modele, int dateAchat, int prixAchat, String numeroImmatriculation, String permis, int volume){
        super(modele, dateAchat, prixAchat, numeroImmatriculation, permis);
        this.volume = volume;
    }
}