public sealed class Person permits Student, Mitarbeiter{
    private final String name;
    private final Datum geburtsdatum;
    private String email;
    private Veranstaltung[] veranstaltungen;
    private int anzahlVeranstaltungen;

    public Person(String name, Datum geburtsdatum, String email, int maxVeranstaltungen) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Ungültiger Name!");
        this.name = name;
        if (geburtsdatum == null) throw new IllegalArgumentException("Ungültiges Geburtsdatum!");
        this.geburtsdatum = geburtsdatum;
        setEmail(email);
        this.veranstaltungen = new Veranstaltung[maxVeranstaltungen];
        this.anzahlVeranstaltungen = 0;
    }

    @Override   // überschreibt die vorhandene Methode aus Object.toString()
    public String toString() {
        return name;
    }

    // keine Override, da die Methode hier erst definiert wird und nichts überschreibt
    public String info() {return geburtsdatum + ", " + email;}

    public String getName() {return name;}
    public Datum getGeburtsdatum() { return geburtsdatum;}
    public String getEmail() {return email;}
    public void setEmail(String email) {
        if (email == null || !email.contains("@")) throw new IllegalArgumentException("Ungültige Email!");
        this.email = email;
    }

    public int getAnzahlVeranstaltungen() {
        return anzahlVeranstaltungen;
    }

    public int veranstaltungSuchen(Veranstaltung v) {
        for (int i = 0; i < anzahlVeranstaltungen; i++) {
            if (veranstaltungen[i] == v) {
                return i;
            }
        }
        return -1;
    }

    public boolean veranstaltungHinzufuegen(Veranstaltung v) {
        if (v == null) throw new IllegalArgumentException("Ungültige Veranstaltung!");
        if (veranstaltungSuchen(v) != -1) {
            System.out.println(this + ": " + v + " bereits enthalten.");
            return false;
        }
        if (anzahlVeranstaltungen >= veranstaltungen.length) {
            System.out.println(this + ": maximale Anzahl Veranstaltungen erreicht.");
            return false;
        }
        veranstaltungen[anzahlVeranstaltungen] = v;
        anzahlVeranstaltungen++;
        return true;
    }

    public void veranstaltungEntfernen(Veranstaltung v) {
        if (v == null) throw new IllegalArgumentException("Ungültige Veranstaltung!");
        int index = veranstaltungSuchen(v);
        if (index == -1) {
            System.out.println(this + ": " + v + " nicht enthalten.");
            return;
        }
        for (int i = index; i < anzahlVeranstaltungen  - 1; i++) {
            veranstaltungen[i] = veranstaltungen[i + 1];
        }
        veranstaltungen[anzahlVeranstaltungen - 1] = null;
        anzahlVeranstaltungen--;
    }

    public String veranstaltungenAusgeben() {
        String ergebnis = "";
        for (int i = 0; i < anzahlVeranstaltungen; i++) {
            ergebnis += veranstaltungen[i];

            if (i < anzahlVeranstaltungen - 1) ergebnis += ", ";
        }
        return ergebnis;
    }
}
