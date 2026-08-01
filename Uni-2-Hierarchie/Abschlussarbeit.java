public final class Abschlussarbeit extends Leistung{
    private final Dozent zweitpruefer;
    private final String thema;

    public Abschlussarbeit(Student pruefling, Dozent pruefer, Datum datum, float note, Dozent zweitpruefer, String thema) {
        super(pruefling, pruefer, datum, note);
        if (zweitpruefer == null || zweitpruefer.equals(pruefer)) throw new IllegalArgumentException("Ungültiger Zweitprüfer!");
        this.zweitpruefer = zweitpruefer;
        if (thema == null || thema.trim().isEmpty()) throw new IllegalArgumentException("Ungültiges Thema!");
        this.thema = thema;
    }

    @Override   // überschreibt die vorhandene Methode aus Object.toString()
    public String toString() {
        return "Abschlussarbeit: " + thema + ": " + getNote();
    }

    // keine Override, da die Methode hier erst deiniert wird und nichts überschreibt
    public String info() {
        return "Abschlussarbeit: " + thema + " ("
                + "Prüfer: " + getPruefer() + ", "
                + "Zweitprüfer: " + zweitpruefer + ", "
                + "Datum: " + getDatum() + ", "
                + "Note: "+ getNote() + ")";
    }

    public Dozent getZweitpruefer() { return zweitpruefer; }
    public String getThema() { return thema; }

    @Override
    public String getName() {
        return thema;
    }
}
