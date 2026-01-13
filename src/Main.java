import Class.Autocar;
import ClassTD4.Compte;
import ClassTD4.CompteEpargne;
import ClassTD4.CompteException;
import ClassTD4.Pile;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Pile pile = new Pile(new Object[10]);

        // On test la pile avec un compte
        Compte c1 = new Compte(1000, 0);
        Compte c2 = new CompteEpargne(1000, 0, 10);

        pile.empile(c1);
        pile.empile(c2);

        Compte compte = (Compte) pile.sommet();
        System.out.println(compte.toString());

        pile.depile();

        Compte compte2 = (Compte) pile.sommet();
        System.out.println(compte2.toString());

    }
}
