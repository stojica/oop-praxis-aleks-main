package vorlage;

public class Goblin extends Einheit implements Fernkampf, Gift {

    @Override
    public boolean kannAngreifen(Einheit ziel) {
        // Ein Goblin kann Menschen, Zwerge und Schafe angreifen
        return ziel.lebtNoch() && (ziel instanceof Mensch || ziel instanceof Zwerg || ziel instanceof Schaf);
    }

    @Override
    public String toString() {
        return "Goblin " + super.toString();
    }
}