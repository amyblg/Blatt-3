public final class Vorlesung extends Veranstaltung {
    private Dozent dozent;
    private Uebung[] uebungen;
    private int anzahlUebungen;


    public Vorlesung(String name, Datum datum, Zeit zeit, Veranstaltungsraum raum, int maxTeilnehmer, Dozent dozent) {
        super(name, datum, zeit, raum, maxTeilnehmer);
        setDozent(dozent);
        this.uebungen = new Uebung[10];
        this.anzahlUebungen = 0;
    }

    @Override   // überschreibt Veranstaltung.toString()
    public String toString() {
        return "Vorlesung " + super.toString();
    }

    @Override   // überschreibt Veranstaltung.info()
    public String info() {
        return this + "(" + super.info() + ", Dozent: " + dozent + ", "
                + "Übungen: " + uebungenAusgeben() + ", "
                + "Teilnehmer: " + teilnehmerAusgeben() + ")";
    }

    public Dozent getDozent() {return dozent;}
    public void setDozent(Dozent dozent) {
        if (dozent == null) throw new IllegalArgumentException("Ungültiger Dozent");
        if (dozent.veranstaltungHinzufuegen(this)) {
            if (this.dozent != null) this.dozent.veranstaltungEntfernen(this);
            this.dozent = dozent;
        }
    }

    private int uebungSuchen(Uebung u) {
        for (int i = 0; i < anzahlUebungen; i++) {
            if (uebungen[i] == u) {
                return i;
            }
        }
        return -1;
    }

    public boolean uebungHinzufuegen(Uebung u) {
        if (u == null) throw new IllegalArgumentException("Ungültige Übung!");
        if (uebungSuchen(u) != -1) {
            System.out.println(this + ": " + u + " bereits enthalten.");
            return false;
        }
        if (anzahlUebungen >= uebungen.length) {
            System.out.println(this + ": maximale Anzahl Übungen erreicht.");
            return false;
        }
        uebungen[anzahlUebungen] = u;
        anzahlUebungen++;
        return true;
    }

    public void uebungEntfernen(Uebung u) {
        if (u == null) throw new IllegalArgumentException("Ungültige Übung!");
        int index = uebungSuchen(u);
        if (index == -1) {
            System.out.println(u + " nicht enthalten.");
            return;
        }
        for (int i = index; i < anzahlUebungen  - 1; i++) {
            uebungen[i] = uebungen[i + 1];
        }
        uebungen[anzahlUebungen - 1] = null;
        anzahlUebungen--;
    }

    public String uebungenAusgeben() {
        String ergebnis = "";
        for (int i = 0; i < anzahlUebungen; i++) {
            ergebnis += uebungen[i];

            if (i < anzahlUebungen - 1) ergebnis += ", ";
        }
        return ergebnis;
    }
}
