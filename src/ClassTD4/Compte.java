package ClassTD4;

public class Compte {
    int credit;
    int debit;

    public Compte(int credit, int debit) {
        this.credit = credit;
        this.debit = debit;
    }

    @Override
    public String toString() {
        return "Compte{" +
                "credit=" + credit +
                ", debit=" + debit +
                '}';
    }

    public void deposer(int montant) {
        if (montant <= 0) {
            throw new CompteException(1, "deposer");
        } this.debit =+ montant;
    }

    public void retirer(int montant) {
        if (montant > this.debit) {
            throw new CompteException(2, "retirer");
        }
        this.debit =- montant;
    }
}
