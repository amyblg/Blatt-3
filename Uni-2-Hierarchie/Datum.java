public record Datum(int tag, int monat, int jahr) {
    public Datum {
        if (tag < 1 || tag > 31) throw new IllegalArgumentException("Ungültiger Tag!");
        if (monat < 1 || monat > 12) throw new IllegalArgumentException("Ungültiger Monat!");
        if (jahr < 1950) throw new IllegalArgumentException("Ungültiges Jahr!");
    }

    @Override   // überschreibt die vorhandene Methode aus Object.toString()
    public String toString() {
        return String.format("%02d.%02d.%04d", tag, monat, jahr);
    }
}