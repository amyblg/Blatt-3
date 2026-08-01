public record Datum(int tag, int monat, int jahr) implements Comparable<Datum>{
    public Datum {
        if (tag < 1 || tag > 31) throw new IllegalArgumentException("Ungültiger Tag!");
        if (monat < 1 || monat > 12) throw new IllegalArgumentException("Ungültiger Monat!");
        if (jahr < 1950) throw new IllegalArgumentException("Ungültiges Jahr!");
    }

    @Override   // überschreibt die vorhandene Methode aus Object.toString()
    public String toString() {
        return String.format("%02d.%02d.%04d", tag, monat, jahr);
    }

    @Override
    public int compareTo(Datum other) {
        // Erst Jahr vergleichen:
        if (this.jahr != other.jahr) {
            return this.jahr - other.jahr;
            // 2020 - 2021 = -1 → negativ → 2020 kommt zuerst ✅
        }
        // Jahre gleich → Monat vergleichen:
        if (this.monat != other.monat) {
            return this.monat - other.monat;
        }
        // Monate gleich → Tag vergleichen:
        return this.tag - other.tag;
    }
}