public non-sealed class Mitarbeiter extends Person {
    private final int personalNummer;
    private double gehalt;
    private Buero buero;
    private Integer telefonNummer;
    private Dozent vorgesetzter;

    public Mitarbeiter(String name, Datum geburtsdatum, String email, int maxVeranstaltungen,
                       int personalnummer, double gehalt, Buero buero, Integer telefonNummer) {
        super(name, geburtsdatum, email, maxVeranstaltungen);
        if (personalnummer < 1000) throw new IllegalArgumentException("Ungültige Personalnummer!");
        this.personalNummer = personalnummer;
        setGehalt(gehalt);
        setBuero(buero);
        setTelefonNummer(telefonNummer);
    }

    public String infoDetails() {
        return super.info() + ", Personalnummer: " + personalNummer + ", " + gehalt + "Eur"
                + (buero != null ? ", " + buero : "")
                + (telefonNummer != null ? ", Tel.: " + telefonNummer : "")
                + (vorgesetzter != null ? ", Vorgesetzter: " + vorgesetzter : "");
    }

    @Override   // überschreibt Person.info()
    public String info() {
        return this + "(" + infoDetails()
                + (getAnzahlVeranstaltungen() > 0 ? ", Veranstaltungen: " + veranstaltungenAusgeben() : "")
                + ")";
    }

    public int getPersonalNummer() {return personalNummer;}
    public double getGehalt() {return gehalt;}
    public void setGehalt(double gehalt) {
        if (gehalt < 0 || gehalt < this.gehalt) throw new IllegalArgumentException("Ungültiges Gehalt!"); // das geht, weil double standardmäßig mit 0.0 initialisiert wird
        this.gehalt = gehalt;
    }
    public Buero getBuero() {return buero;}
    public void setBuero(Buero b) {
        if (b != null && b.mitarbeiterHinzufuegen(this)) {
            if (buero != null) buero.mitarbeiterEntfernen(this);  // Mitarbeiter aus altem Büro entfernen
            buero = b;
        }
    }
    public Integer getTelefonNummer() {return telefonNummer;}
    public void setTelefonNummer(Integer t) {
        if (t != null && (t < 10000 || t > 99999)) throw new IllegalArgumentException("Unglültige Telefonnummer!");
        telefonNummer = t;
    }
    public Dozent getVorgesetzter() {return vorgesetzter;}
    public void setVorgesetzter(Dozent vorgesetzter) {
        if (vorgesetzter != null && vorgesetzter == this)
            throw new IllegalArgumentException("Unglültiger Vorgesetzter!");
        this.vorgesetzter = vorgesetzter;
    }
}