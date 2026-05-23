public record Zeit(int stunden, int minuten) {
    public Zeit {
        if (stunden < 0 || stunden > 23) throw new IllegalArgumentException("Ungültige Stunde!");
        if (minuten < 0 || minuten > 59) throw new IllegalArgumentException("Ungültiger Minute!");
    }

    @Override   // überschreibt die vorhandene Methode aus Object.toString()
    public String toString() {
        return String.format("%02d:%02d Uhr", stunden, minuten);
    }
}