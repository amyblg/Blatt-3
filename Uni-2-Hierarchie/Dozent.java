enum Titel {
    PROF_DR("Prof. Dr."),
    JUNIOR_PROF_DR("Jun.-Prof. Dr."),
    DR("Dr.");

    private final String displayName;

    Titel(String displayName) {this.displayName = displayName;}

    public String toString() {return displayName;}
}

public final class Dozent extends Mitarbeiter {
    private Titel titel;
    private String fachgebiet;
    private Mitarbeiter sekretaer;

    public Dozent(String name, Datum geburtsdatum, String email,
                  int personalnummer, double gehalt, Buero buero, int telefonNummer,
                  Titel titel, String fachgebiet) {
        super(name, geburtsdatum, email, 2, personalnummer, gehalt, buero, telefonNummer);
        setTitel(titel);
        setFachgebiet(fachgebiet);
    }

    @Override   // überschreibt Person.toString()
    public String toString() {
        return titel + " " + getName();
    }

    @Override   // überschreibt Mitarbeiter.info()
    public String info() {
        return this + "(" + infoDetails()
                + (sekretaer != null ? ", Sekretär: " + sekretaer : "")
                + ", Fachgebiet: " + fachgebiet
                + (getAnzahlVeranstaltungen() > 0 ? ", Veranstaltungen: " + veranstaltungenAusgeben() : "")
                + ")";
    }

    public Titel getTitel() {return titel;}
    public void setTitel(Titel titel) {
        if (titel == null) throw new IllegalArgumentException("Ungültiger Titel!");
        this.titel = titel;
    }
    public String getFachgebiet() {return fachgebiet;}
    public void setFachgebiet(String fachgebiet) {
        if (fachgebiet == null || fachgebiet.trim().isEmpty()) throw new IllegalArgumentException("Ungültiges Fachgebiet!");
        this.fachgebiet = fachgebiet;
    }
    public Mitarbeiter getSekretaer() {return sekretaer;}
    public void setSekretaer(Mitarbeiter sekretaer) {this.sekretaer = sekretaer;}

    public void noteGeben(Student pruefling, Datum datum, float note, Veranstaltung veranstaltung) {
        Leistungskonto l = pruefling.getLeistungskonto();
        Pruefung p = new Pruefung(pruefling, this, datum, note, veranstaltung);
        l.leistungHinzufuegen(p);
    }

    public void noteGeben(Student pruefling, Datum datum, float note, Dozent zweitpruefer, String thema) {
        Leistungskonto l = pruefling.getLeistungskonto();
        Abschlussarbeit a = new Abschlussarbeit(pruefling, this, datum, note, zweitpruefer, thema);
        l.leistungHinzufuegen(a);
    }
}
