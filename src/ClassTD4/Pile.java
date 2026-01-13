package ClassTD4;

public class Pile implements PileInterface {
    private final Object[] pile;
    private int sommet = 0; // number of items in the stack

    public Pile(Object[] taillePile) {
        pile = taillePile;
    }

    public int taille() {
        return sommet;
    }

    @Override
    public void empile(Object elt) {
        if (sommet < pile.length) {
            pile[sommet++] = elt;
        } else {
            throw new RuntimeException("Pile pleine !");
        }
    }

    @Override
    public void depile() {
        if (sommet > 0) {
            pile[--sommet] = null;
        } else {
            throw new RuntimeException("Pile vide !");
        }
    }

    @Override
    public boolean pileVide() {
        return sommet == 0;
    }

    @Override
    public Object sommet() {
        if (sommet == 0) return null;
        return pile[sommet - 1];
    }
}
