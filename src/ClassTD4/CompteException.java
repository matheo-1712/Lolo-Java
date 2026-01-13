package ClassTD4;

public class CompteException extends RuntimeException {

    int numErreur;
    String methode;

    public CompteException(int numErreur, String methode) {
        this.numErreur = numErreur;
        this.methode = methode;
    }

    public int getNumErreur() {
        return numErreur;
    }

    public String getMethode() {
        return methode;
    }
}
