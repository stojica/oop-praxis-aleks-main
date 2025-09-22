package vorlage;

public class Schaf extends Einheit {

    @Override
    public boolean kannAngreifen(Einheit ziel) {
        // Ein Schaf kann niemanden angreifen
        return false;
    }

    @Override
    public void werdeAngegriffen(int schaden) {
        super.werdeAngegriffen(schaden); // Normale Schadenslogik ausführen

        // Zusätzliche Konsolenausgabe
        if (this.lebtNoch()) {
            System.out.println("-> Ein Schaf versucht zu fliehen.");
        } else {
            System.out.println("-> Ein Schaf fiel den Horden zum Opfer!");
        }
    }

    @Override
    public String toString() {
        return "Schaf " + super.toString();
    }
}