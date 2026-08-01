public class StudHilfskraft extends Student implements IMitarbeiter {

    // Mitarbeiter Attribute
    private int personalnr;
    private double gehalt;
    private Veranstaltung [] betreuVeranstaltungen;
    private int anzahlBetreuVeranstaltungen;

    public StudHilfskraft(String pName, Datum pGeburtsdatum, String pEmail,
                          int pMatrikelnr, Studiengang pStudiengang,
                          int pPersonalnr, double pGehalt) {
        super(pName, pGeburtsdatum, pEmail, pMatrikelnr, pStudiengang); // ← Student Konstruktor
        if (pPersonalnr < 1000) {
            throw new IllegalArgumentException("Personalnummer ungültig!");
        }
        if (pGehalt < 0) {
            throw new IllegalArgumentException("Gehalt ungültig!");
        }
        this.personalnr = pPersonalnr;
        this.gehalt = pGehalt;
        this.betreuVeranstaltungen = new Veranstaltung[2];
        this.anzahlBetreuVeranstaltungen = 0;
    }

    @Override
    public int getPersonalnr() {
        return personalnr; // ← nicht mehr 0!
    }

    @Override
    public double getGehalt() {
        return gehalt; // ← nicht mehr 0!
    }

    @Override
    public void setGehalt(double pGehalt) {
        if (pGehalt < 0) {
            throw new IllegalArgumentException("Gehalt ungültig!");
        }
        this.gehalt = pGehalt;
    }

    public boolean veranstaltungHinzufuegen(Veranstaltung pVeranstaltung){
        if (anzahlBetreuVeranstaltungen >= 2){
            throw new IllegalArgumentException("Es kann keine weitere Veranstaltung betreut werden");
        }
        betreuVeranstaltungen[anzahlBetreuVeranstaltungen] = pVeranstaltung;
        anzahlBetreuVeranstaltungen++;
        return true;
    }
}