package vorlage;

public class Ork extends Einheit implements SchwereRuestung {

    @Override
    public boolean kannAngreifen(Einheit ziel) {
        // Ein Ork kann Menschen, Zwerge und Schafe angreifen
        return ziel.lebtNoch() && (ziel instanceof Mensch || ziel instanceof Zwerg || ziel instanceof Schaf);
    }

    @Override
    public String toString() {
        return "Ork " + super.toString();
    }
}