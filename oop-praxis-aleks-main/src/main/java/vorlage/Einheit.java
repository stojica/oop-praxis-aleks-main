package vorlage;

import java.util.Random;

/**
 * Abstrakte Oberklasse für alle Kampfteilnehmer.
 * Implementiert Comparable, um Einheiten nach Initiative sortieren zu können.
 */
public abstract class Einheit implements Comparable<Einheit> {

    protected int lebenspunkte;
    protected int initiative;

    /**
     * Konstruktor für eine Einheit.
     * Setzt die Lebenspunkte auf 20 und die Initiative auf einen
     * zufälligen Wert zwischen 0 und 100.
     */
    public Einheit() {
        this.lebenspunkte = 20;
        this.initiative = new Random().nextInt(101); // Zufallszahl von 0 bis 100
    }

    // --- Getter-Methoden (Nötig für die Test-Klasse) ---

    public int getLebenspunkte() {
        return lebenspunkte;
    }

    public int getInitiative() {
        return initiative;
    }

    /**
     * Prüft, ob die Einheit noch positive Lebenspunkte hat.
     * @return true, wenn die Einheit noch lebt, sonst false.
     */
    public boolean lebtNoch() {
        return this.lebenspunkte > 0;
    }

    /**
     * Verrechnet den erlittenen Schaden mit den Lebenspunkten.
     * @param schaden Die Höhe des Schadens.
     */
    public void werdeAngegriffen(int schaden) {
        this.lebenspunkte -= schaden;
    }

    /**
     * Wickelt einen kompletten Angriff auf ein Ziel ab.
     * @param ziel Die Einheit, die angegriffen werden soll.
     */
    public void attackiere(Einheit ziel) {
        if (this.kannAngreifen(ziel)) {
            // Schadensberechnung nach den Regeln aus dem PDF (v)
            int basisSchaden = 2;
            int fernkampfSchaden = 0;
            int giftSchaden = 0;

            if (this instanceof Fernkampf) {
                fernkampfSchaden = 2;
            }

            if (this instanceof Gift) {
                giftSchaden = 2;
            }

            int normalerSchaden = basisSchaden + fernkampfSchaden;

            if (ziel instanceof SchwereRuestung) {
                normalerSchaden /= 2; // Schaden wird halbiert
            }

            int gesamtSchaden = normalerSchaden + giftSchaden;

            // Konsolenausgabe wie in Aufgabe 6c gefordert
            System.out.println(
                    this + " hat " + ziel + " mit "
                            + gesamtSchaden + " Schaden angegriffen."
            );

            ziel.werdeAngegriffen(gesamtSchaden);
        }
    }

    /**
     * Abstrakte Methode, die jede Unterklasse implementieren muss.
     * @param ziel Das potentielle Ziel.
     * @return true, wenn ein Angriff erlaubt ist.
     */
    public abstract boolean kannAngreifen(Einheit ziel);

    /**
     * Implementiert die Vergleichslogik für die absteigende Sortierung nach Initiative.
     */
    @Override
    public int compareTo(Einheit andereEinheit) {
        // Parameter umgedreht für absteigende Sortierung (höchste Initiative zuerst)
        return Integer.compare(andereEinheit.initiative, this.initiative);
    }

    /**
     * Überschreibt die toString-Methode für eine saubere Ausgabe.
     * @return Ein String der Form "(Lebenspunkte, Initiative)".
     */
    @Override
    public String toString() {
        return "(LP: " + this.lebenspunkte + ", Ini: " + this.initiative + ")";
    }
}