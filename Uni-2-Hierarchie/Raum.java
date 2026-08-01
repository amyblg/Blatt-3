public abstract sealed class Raum permits Veranstaltungsraum, Buero {
    private final String raumNummer;

    public Raum(String raumNummer) {
        if (raumNummer == null || raumNummer.trim().isEmpty()) throw new IllegalArgumentException("Ungültige Raumnummer!");
        this.raumNummer = raumNummer;
    }

    @Override   // überschreibt die vorhandene Methode aus Object.toString()
    public String toString() { return raumNummer; }

    public String getRaumNummer() { return raumNummer; }
}
