package Class;

class Vehicule {
    private int id;
    private String modele;
    int dateAchat;
    int prixAchat;
    private String numeroImmatriculation;
    private String permis;

    private static int nbVehicules = 0;

    protected Vehicule(String modele, int dateAchat, int prixAchat, String numeroImmatriculation, String permis) {
        this.id = nbVehicules++;
        this.modele = modele;
        this.dateAchat = dateAchat;
        this.prixAchat = prixAchat;
        this.numeroImmatriculation = numeroImmatriculation;
        this.permis = permis;
    }

    protected Vehicule() {
        this.id = nbVehicules++;
        this.modele = "Inconnu";
        this.dateAchat = 0;
        this.prixAchat = 0;
        this.numeroImmatriculation = "Inconnu";
        this.permis = "Inconnu";
    }

    public int age(){
        return 2024 - this.dateAchat;
    }

    public int coutLocation() {
        if (this.age() < 1) {
            return this.prixAchat / 200;
        } else {
            return this.prixAchat / 150;
        }
    }

    public void RAZ() {
        nbVehicules = 0;
    }






}

