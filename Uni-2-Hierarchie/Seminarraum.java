public final class Seminarraum extends Veranstaltungsraum {
    private int anzahlWhiteboards;
    private int anzahlTische;

    public Seminarraum(String raumNummer, int kapazitaet, int anzahlWhiteboards, int anzahlTische) {
        super(raumNummer, kapazitaet);
        setAnzahlWhiteboards(anzahlWhiteboards);
        setAnzahlTische(anzahlTische);
    }

    @Override   // überschreibt Raum.toString()
    public String toString() { return "Seminarraum " + super.toString();}

    @Override   // überschreibt Veranstaltungsraum.info()
    public String info() {
        return toString() + "(" + super.info() + ", "
                + anzahlWhiteboards + (anzahlWhiteboards == 1 ? " Whiteboard" : " Whiteboards") + ", "
                + anzahlTische + (anzahlTische == 1 ? " Tisch" : " Tische") + ", "
                + "Veranstaltungen: " + veranstaltungenAusgeben() + ")";
    }

    public int getAnzahlWhiteboards() {return anzahlWhiteboards;}
    public void setAnzahlWhiteboards(int a) {
        if (anzahlWhiteboards < 0) throw new IllegalArgumentException("Ungültige Anzahl Whiteboards!");
        anzahlWhiteboards = a;
    }
    public int getAnzahlTische() {return anzahlTische;}
    public void setAnzahlTische(int a) {
        if (anzahlTische < 0) throw new IllegalArgumentException("Ungültige Anzahl Tische!");
        anzahlTische = a;
    }
}
