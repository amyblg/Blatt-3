public abstract sealed class Person permits Student, Mitarbeiter{
    private final String name;
    private final Datum geburtsdatum;
    private String email;
    private Liste<Veranstaltung> veranstaltungen;

    public Person(String name, Datum geburtsdatum, String email, int maxVeranstaltungen) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Ungültiger Name!");
        this.name = name;
        if (geburtsdatum == null) throw new IllegalArgumentException("Ungültiges Geburtsdatum!");
        this.geburtsdatum = geburtsdatum;
        setEmail(email);
        this.veranstaltungen = new Liste<>(maxVeranstaltungen);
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
        return veranstaltungen.getAnzahl();
    }

    public int veranstaltungSuchen(Veranstaltung v) {
        return veranstaltungen.suchen(v); // ← delegieren!
    }

    public boolean veranstaltungHinzufuegen(Veranstaltung v) {
        if (v == null) throw new IllegalArgumentException("Ungültige Veranstaltung!");
        if (veranstaltungSuchen(v) != -1) {
            System.out.println(this + ": " + v + " bereits enthalten.");
            return false;
        }
        veranstaltungen.hinzufuegen(v);
        return true;
    }

    public void veranstaltungEntfernen(Veranstaltung v) {
        veranstaltungen.entfernen(v);
    }

    public String veranstaltungenAusgeben() {
        return veranstaltungen.ausgeben();
    }
}
