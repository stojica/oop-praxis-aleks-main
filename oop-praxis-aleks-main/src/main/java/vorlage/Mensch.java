package vorlage;

public class Mensch extends Einheit implements SchwereRuestung, Fernkampf {

    @Override
    public boolean kannAngreifen(Einheit ziel) {
        // Ein Mensch kann Orks, Goblins und Schafe angreifen
        return ziel.lebtNoch() && (ziel instanceof Ork || ziel instanceof Goblin || ziel instanceof Schaf);
    }

    @Override
    public String toString() {
        return "Mensch " + super.toString();
    }
}