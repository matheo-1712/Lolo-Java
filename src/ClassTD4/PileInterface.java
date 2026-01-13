package ClassTD4;

public interface PileInterface {
    Object[] pile = new Object[10];
    void empile(Object elt);
    void depile();
    boolean pileVide();
    Object sommet();
}
