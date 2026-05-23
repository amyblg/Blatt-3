public final class Buero extends Raum {
    private String drucker;
    private Mitarbeiter[] mitarbeiter;
    private int anzahlMitarbeiter;

    public Buero(String raumNummer, String drucker, int maxMitarbeiter) {
        super(raumNummer);
        setDrucker(drucker);
        if (maxMitarbeiter < 0) throw new IllegalArgumentException("Ungültige Mitarbeitergrenze!");
        this.mitarbeiter = new Mitarbeiter[maxMitarbeiter];
        this.anzahlMitarbeiter = 0;
    }

    @Override   // überschreibt Buero.toString()
    public String toString() { return "Büro " + super.toString();}

    // keine Override, da die Methode hier erst definiert wird und nichts überschreibt
    public String info() {
        return toString() + "(" + (drucker != null ? "Drucker: " + drucker + ", " : "")
                + "Mitarbeiter: " + mitarbeiterAusgeben() + ")";
    }

    public String getDrucker() {return drucker;}
    public void setDrucker(String drucker) {
        if (drucker != null && drucker.trim().isEmpty()) throw new IllegalArgumentException("Ungültiger Drucker");
        this.drucker = drucker;
    }

    public int mitarbeiterSuchen(Mitarbeiter m) {
        for (int i = 0; i < anzahlMitarbeiter; i++) {
            if (mitarbeiter[i] == m) {
                return i;
            }
        }
        return -1;
    }

    public boolean mitarbeiterHinzufuegen(Mitarbeiter m) {
        if (m == null) throw new IllegalArgumentException("Ungültiger Mitarbeiter!");
        if (mitarbeiterSuchen(m) != -1) {
            System.out.println(this + ": " + m + " bereits enthalten.");
            return false;
        }
        if (anzahlMitarbeiter >= mitarbeiter.length) {
            System.out.println(this + ": Maximale Anzahl Mitarbeiter erreicht.");
            return false;
        }
        mitarbeiter[anzahlMitarbeiter] = m;
        anzahlMitarbeiter++;
        return true;
    }

    public void mitarbeiterEntfernen(Mitarbeiter m) {
        if (m == null) throw new IllegalArgumentException("Ungültiger Mitarbeiter!");
        int index = mitarbeiterSuchen(m);
        if (index == -1) {
            System.out.println(this + ": " + m + " nicht enthalten.");
            return;
        }
        for (int i = index; i < anzahlMitarbeiter  - 1; i++) {
            mitarbeiter[i] = mitarbeiter[i + 1];
        }
        mitarbeiter[anzahlMitarbeiter - 1] = null;
        anzahlMitarbeiter--;
    }

    public String mitarbeiterAusgeben() {
        String ergebnis = "";
        for (int i = 0; i < anzahlMitarbeiter; i++) {
            ergebnis += mitarbeiter[i];

            if (i < anzahlMitarbeiter - 1) ergebnis += ", ";
        }
        return ergebnis;
    }
}
