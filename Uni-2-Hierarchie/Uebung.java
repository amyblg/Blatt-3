public final class Uebung extends Veranstaltung {
    private Mitarbeiter tutor;

    public Uebung(String name, Datum datum, Zeit zeit, Veranstaltungsraum raum, int maxTeilnehmer, Mitarbeiter tutor) {
        super(name, datum, zeit, raum, maxTeilnehmer);
        setTutor(tutor);
    }

    @Override   // überschreibt Veranstaltung.info()
    public String info() {
        return this + " (" + super.info() + ", Tutor: " + tutor + ", "
                + "Teilnehmer: " + teilnehmerAusgeben() + ")";
    }

    public Mitarbeiter getTutor() {return tutor;}
    public void setTutor(Mitarbeiter tutor) {
        if (tutor == null) throw new IllegalArgumentException("Ungültiger Tutor");
        if (tutor.veranstaltungHinzufuegen(this)) {
            if (this.tutor != null) this.tutor.veranstaltungEntfernen(this);
            this.tutor = tutor;
        }
    }
}
