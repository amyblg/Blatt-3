public final class Pruefung extends Leistung {
    private final Veranstaltung veranstaltung;

    public Pruefung(Student pruefling, Dozent pruefer, Datum datum, float note, Veranstaltung veranstaltung) {
        super(pruefling, pruefer, datum, note);
        if (veranstaltung == null) throw new IllegalArgumentException("Ungültige Veranstaltung!");
        if (pruefling.veranstaltungSuchen(veranstaltung) == -1) throw new IllegalArgumentException("Fehlende Anmeldung!");
        this.veranstaltung = veranstaltung;
    }

    @Override   // überschreibt die vorhandene Methode aus Object.toString()
    public String toString() {
        return "Prüfung: " + veranstaltung + ": " + getNote();
    }

    // keine Override, da die Methode hier erst deiniert wird und nichts überschreibt
    public String info() {
        return "Prüfung: " + veranstaltung + " ("
                + "Prüfer: " + getPruefer() + ", "
                + "Datum: " + getDatum() + ", "
                + "Note: "+ getNote() + ")";
    }

    public Veranstaltung getVeranstaltung() { return veranstaltung; }

    @Override
    public String getName() {
        return veranstaltung.toString();
    }
}