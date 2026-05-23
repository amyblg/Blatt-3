public final class Poolraum extends Veranstaltungsraum {
    private int anzahlComputer;

    public Poolraum(String raumNummer, int kapazitaet, int anzahlComputer) {
        super(raumNummer, kapazitaet);
        setAnzahlComputer(anzahlComputer);
    }

    @Override   // überschreibt Raum.toString()
    public String toString() { return "Poolraum " + super.toString();}

    @Override   // überschreibt Veranstaltungsraum.info()
    public String info() {
        return toString() + "(" + super.info() + ", " + anzahlComputer + " Computer, "
                + "Veranstaltungen: " + veranstaltungenAusgeben() + ")";
    }

    public int getAnzahlComputer() {return anzahlComputer;}
    public void setAnzahlComputer(int a) {
        if (anzahlComputer < 0) throw new IllegalArgumentException("Ungültige Anzahl Computer!");
        anzahlComputer = a;
    }
}