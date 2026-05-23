public final class Hoersaal extends Veranstaltungsraum {
    private int anzahlBeamer;
    private int anzahlTafeln;

    public Hoersaal(String raumNummer, int kapazitaet, int anzahlBeamer, int anzahlTafeln) {
        super(raumNummer, kapazitaet);
        setAnzahlBeamer(anzahlBeamer);
        setAnzahlTafeln(anzahlTafeln);
    }

    @Override   // überschreibt Raum.toString()
    public String toString() { return "Hörsaal " + super.toString();}

    @Override   // überschreibt Veranstaltungsraum.info()
    public String info() {
        return toString() + "(" + super.info() + ", "
                + anzahlBeamer + " Beamer, "
                + anzahlTafeln + (anzahlTafeln == 1 ? " Tafel" : " Tafeln")
                + ", Veranstaltungen: " + veranstaltungenAusgeben() + ")";
    }

    public int getAnzahlBeamer() {return anzahlBeamer;}
    public void setAnzahlBeamer(int a) {
        if (anzahlBeamer < 0) throw new IllegalArgumentException("Ungültige Anzahl Beamer!");
        anzahlBeamer = a;
    }
    public int getAnzahlTafeln() {return anzahlTafeln;}
    public void setAnzahlTafeln(int a) {
        if (anzahlTafeln < 0) throw new IllegalArgumentException("Ungültige Anzahl Tafeln!");
        anzahlTafeln = a;
    }
}
