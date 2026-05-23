public sealed class Veranstaltungsraum extends Raum permits Hoersaal, Seminarraum, Poolraum {
    private final int kapazitaet;
    private Veranstaltung[] veranstaltungen;
    private int anzahlVeranstaltungen;

    public Veranstaltungsraum(String raumNummer, int kapazitaet) {
        super(raumNummer);
        if (kapazitaet < 0) throw new IllegalArgumentException("Ungültige Kapazität!");
        this.kapazitaet = kapazitaet;
        this.veranstaltungen = new Veranstaltung[10];
        this.anzahlVeranstaltungen = 0;
    }

    // keine Override, da die Methode hier erst definiert wird und nichts überschreibt
    public String info() { return "Kapazität: " + kapazitaet;}

    public int getKapazität() {return kapazitaet;}

    public int veranstaltungSuchen(Veranstaltung v) {
        for (int i = 0; i < anzahlVeranstaltungen; i++) {
            if (veranstaltungen[i] == v) {
                return i;
            }
        }
        return -1;
    }

    public boolean veranstaltungHinzufuegen(Veranstaltung v) {
        if (v == null) throw new IllegalArgumentException("Ungültige Veranstaltung!");
        if (veranstaltungSuchen(v) != -1) {
            System.out.println(this + ": " + v + " bereits enthalten.");
            return false;
        }
        if (anzahlVeranstaltungen >= veranstaltungen.length) {
            System.out.println(this + ": maximale Anzahl Veranstaltungen erreicht.");
            return false;
        }
        veranstaltungen[anzahlVeranstaltungen] = v;
        anzahlVeranstaltungen++;
        return true;
    }

    public void veranstaltungEntfernen(Veranstaltung v) {
        if (v == null) throw new IllegalArgumentException("Ungültige Veranstaltung!");
        int index = veranstaltungSuchen(v);
        if (index == -1) {
            System.out.println(this + ": " + v + " nicht enthalten.");
            return;
        }
        for (int i = index; i < anzahlVeranstaltungen  - 1; i++) {
            veranstaltungen[i] = veranstaltungen[i + 1];
        }
        veranstaltungen[anzahlVeranstaltungen - 1] = null;
        anzahlVeranstaltungen--;
    }

    public String veranstaltungenAusgeben() {
        String ergebnis = "";
        for (int i = 0; i < anzahlVeranstaltungen; i++) {
            ergebnis += veranstaltungen[i];

            if (i < anzahlVeranstaltungen - 1) ergebnis += ", ";
        }
        return ergebnis;
    }
}
