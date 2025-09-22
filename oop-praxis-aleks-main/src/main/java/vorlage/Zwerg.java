package vorlage;

public class Zwerg extends Einheit implements SchwereRuestung, Fernkampf {

    @Override
    public boolean kannAngreifen(Einheit ziel) {
        // Ein Zwerg kann Orks, Goblins und Schafe angreifen
        return ziel.lebtNoch() && (ziel instanceof Ork || ziel instanceof Goblin || ziel instanceof Schaf);
    }

    @Override
    public String toString() {
        return "Zwerg " + super.toString();
    }
}