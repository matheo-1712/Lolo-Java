package ClassTD4;

public class CompteEpargne extends Compte {
    int taux;

    @Override
    public String
    toString() {
        return "CompteEpargne{" +
                "taux=" + taux +
                '}';
    }

    public CompteEpargne(int credit, int debit, int taux) {
        super(credit, debit);
        this.taux = taux;
    }

    @Override
    public void deposer(int montant) {
        super.deposer(montant - 1);
    }
}
