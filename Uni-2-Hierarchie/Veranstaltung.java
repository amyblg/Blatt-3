public abstract sealed class Veranstaltung permits Vorlesung, Uebung {
    private String name;
    private Datum datum;
    private Zeit zeit;
    private Veranstaltungsraum raum;
    private Student[] teilnehmer;
    private int anzahlTeilnehmer;

    public Veranstaltung(String name, Datum datum, Zeit zeit, Veranstaltungsraum raum, int maxTeilnehmer) {
        setName(name);
        setDatum(datum);
        setZeit(zeit);
        if (maxTeilnehmer < 0) throw new IllegalArgumentException("Ungültige Teilnehmergrenze!");
        this.teilnehmer = new Student[maxTeilnehmer];
        this.anzahlTeilnehmer = 0;
        setRaum(raum);  // benötigt initialisiertes Teilnehmer Array (teilnehmer.length)
    }

    @Override   // überschreibt die vorhandene Methode aus Object.toString()
    public String toString() {return name;}

    // keine Override, da die Methode hier erst definiert wird und nichts überschreibt
    public String info() {return datum + ", " + zeit + ", " + raum;}

    public String getName() {return name;}
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Ungültiger Name!");
        this.name = name;
    }
    public Datum getDatum() {return datum;}
    public void setDatum(Datum datum) {
        if (datum == null) throw new IllegalArgumentException("Ungültiges Datum!");
        this.datum = datum;
    }
    public Zeit getZeit() {return zeit;}
    public void setZeit(Zeit zeit) {
        if (zeit == null) throw new IllegalArgumentException("Ungültige Zeit!");
        this.zeit = zeit;
    }
    public Veranstaltungsraum getRaum() {return raum;}
    public void setRaum(Veranstaltungsraum raum) {
        if (raum == null) throw new IllegalArgumentException("Ungültiger Raum!");
        if (raum.getKapazität() < teilnehmer.length) {
            System.out.println(this + ": " + raum + " ist zu klein.");
        } else {
            if (raum.veranstaltungHinzufuegen(this)) {
                if (this.raum != null) this.raum.veranstaltungEntfernen(this);  // Veranstaltung aus altem Raum entfernen
                this.raum = raum;
            }
        }
    }

    public int teilnehmerSuchen(Student s) {
        for (int i = 0; i < anzahlTeilnehmer; i++) {
            if (teilnehmer[i] == s) {
                return i;
            }
        }
        return -1;
    }

    public boolean teilnehmerHinzufuegen(Student s) {
        if (s == null) throw new IllegalArgumentException("Ungültiger Teilnehmer!");
        if (teilnehmerSuchen(s) != -1) {
            System.out.println(this + ": " + s + " bereits enthalten.");
            return false;
        }
        if (anzahlTeilnehmer >= teilnehmer.length) {
            System.out.println(this + ": maximale Anzahl Teilnehmer erreicht.");
            return false;
        }
        teilnehmer[anzahlTeilnehmer] = s;
        anzahlTeilnehmer++;
        return true;
    }

    public void teilnehmerEntfernen(Student s) {
        if (s == null) throw new IllegalArgumentException("Ungültiger Teilnehmer!");
        int index = teilnehmerSuchen(s);
        if (index == -1) {
            System.out.println(this + ": " + s + " nicht enthalten.");
            return;
        }
        for (int i = index; i < anzahlTeilnehmer  - 1; i++) {
            teilnehmer[i] = teilnehmer[i + 1];
        }
        teilnehmer[anzahlTeilnehmer - 1] = null;
        anzahlTeilnehmer--;
    }

    public String teilnehmerAusgeben() {
        String ergebnis = "";
        for (int i = 0; i < anzahlTeilnehmer; i++) {
            ergebnis += teilnehmer[i];

            if (i < anzahlTeilnehmer - 1) ergebnis += ", ";
        }
        return ergebnis;
    }
}
