package Class;

public final class Autocar extends Utilitaire {
    int places;
    private static int majoration = 50;

    public Autocar(String modele, int dateAchat, int prixAchat, String numeroImmatriculation, String permis, int places, int volume) {
        super(modele, dateAchat, prixAchat, numeroImmatriculation, permis, volume);
        this.places = places;
    }

    public int coutLocation(){
        if (this.places > 40) {
            return super.coutLocation() + majoration;
        } else {
            return super.coutLocation();
        }
    }

    public static void fixerMajoration(int montant){
        majoration = montant;
    }
}
