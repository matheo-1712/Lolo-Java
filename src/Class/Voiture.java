package Class;

public class Voiture extends Vehicule {
    boolean autoradio;

    private Voiture(String modele, int dateAchat, int prixAchat, String numeroImmatriculation, String permis, boolean autoradio) {
        super(modele, dateAchat, prixAchat, numeroImmatriculation, permis);
        this.autoradio = autoradio;
    }
}
