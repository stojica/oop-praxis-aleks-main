package vorlage;

import java.util.Arrays;
import java.util.Random;

public class Kampf {

    private Einheit[] einheiten;

    // Getter, der für die Test-Klasse benötigt wird
    public Einheit[] getEinheiten() {
        return einheiten;
    }

    public static void main(String[] args) {
        Kampf kampf = new Kampf(15);
        System.out.println("Kampfaufstellung: ");
        System.out.println(kampf);
        System.out.println("\nDer Kampf beginnt!");
        if (kampf.allesSchafe())
            System.out.println("Ausnahmsweise gewinnen die Schafe mangels anderer Interessenten!\n\n");
        else {
            Einheit gewinner = kampf.kaempfen();
            if (gewinner != null) {
                System.out.println("\n" + gewinner + " beendet das Gefecht mit einem letzten beherzten Schlag!\n\n");
            }
            System.out.println("Verbleibende Kaempfer: ");
            System.out.println(kampf);
        }
    }

    public Kampf(int laenge) {
        this.einheiten = new Einheit[laenge];
        Random rand = new Random();
        for (int i = 0; i < laenge; i++) {
            int typ = rand.nextInt(5); // Zufallszahl zwischen 0 und 4
            switch (typ) {
                case 0: this.einheiten[i] = new Mensch(); break;
                case 1: this.einheiten[i] = new Zwerg(); break;
                case 2: this.einheiten[i] = new Ork(); break;
                case 3: this.einheiten[i] = new Goblin(); break;
                case 4: this.einheiten[i] = new Schaf(); break;
            }
        }
        sortiere(); // Einheiten nach Initiative sortieren
    }

    public Kampf(Einheit[] einheiten) {
        // Flache Kopie des Arrays
        this.einheiten = new Einheit[einheiten.length];
        System.arraycopy(einheiten, 0, this.einheiten, 0, einheiten.length);
    }

    private void sortiere() {
        Arrays.sort(this.einheiten);
    }

    private boolean allesSchafe() {
        for (Einheit e : einheiten) {
            if (e.lebtNoch() && !(e instanceof Schaf)) {
                return false; // Es ist noch etwas anderes als ein Schaf am Leben
            }
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Einheit e : einheiten) {
            if (e.lebtNoch()) {
                sb.append(e.toString()).append("\n");
            }
        }
        return sb.toString();
    }

    private Einheit findeNaechstesZiel(int angreiferPosition) {
        Einheit angreifer = this.einheiten[angreiferPosition];
        // Zirkuläre Suche durch das Array
        for (int i = 1; i < this.einheiten.length; i++) {
            int zielPosition = (angreiferPosition + i) % this.einheiten.length;
            Einheit potenziellesZiel = this.einheiten[zielPosition];

            if (angreifer.kannAngreifen(potenziellesZiel)) {
                return potenziellesZiel; // Erstes gültiges Ziel gefunden
            }
        }
        return null; // Kein gültiges Ziel gefunden
    }

    public Einheit kaempfen() {
        Einheit letzterAngreifer = null;
        // Endlosschleife, die abbricht, wenn eine Fraktion gewonnen hat
        while (true) {
            boolean aktionInRunde = false;
            for (int i = 0; i < this.einheiten.length; i++) {
                Einheit angreifer = this.einheiten[i];
                if (angreifer.lebtNoch()) {
                    Einheit ziel = findeNaechstesZiel(i);
                    if (ziel != null) {
                        angreifer.attackiere(ziel);
                        letzterAngreifer = angreifer;
                        aktionInRunde = true;
                    } else if (!(angreifer instanceof Schaf)) {
                        // Wenn ein Kämpfer (kein Schaf) kein Ziel mehr findet, hat seine Fraktion gewonnen.
                        return letzterAngreifer;
                    }
                }
            }
            // Wenn eine ganze Runde lang keine Aktion stattfand, ist der Kampf vorbei.
            if (!aktionInRunde) {
                System.out.println("Der Kampf endet, da keine Angriffe mehr möglich sind.");
                return letzterAngreifer;
            }
        }
    }
}