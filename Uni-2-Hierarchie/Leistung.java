public sealed class Leistung permits Pruefung, Abschlussarbeit {
    private final Student pruefling;
    private final Dozent pruefer;
    private final Datum datum;
    private float note;

    public Leistung(Student pruefling, Dozent pruefer, Datum datum, float note) {
        if (note < 1 || note > 5) throw new IllegalArgumentException("Ungültige Note!");
        if (pruefling == null) throw new IllegalArgumentException("Ungültiger Prüfling!");
        this.pruefling = pruefling;
        if (pruefer == null) throw new IllegalArgumentException("Ungültiger Prüfer!");
        this.pruefer = pruefer;
        if (datum == null) throw new IllegalArgumentException("Ungültiges Datum!");
        this.datum = datum;
        if (note < 1.0f || note > 5.0f) throw new IllegalArgumentException("Ungültige Note!");
        this.note = note;
    }

    public Student getPruefling() { return pruefling; }
    public Dozent getPruefer() { return pruefer; }
    public Datum getDatum() { return datum; }
    public float getNote() { return note; }
}
