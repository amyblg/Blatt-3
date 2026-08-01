public class Doktorant extends Student implements IWissMitarbeiter{

    private String fachgebiet;
    private int personalnr;
    private double gehalt;

    public Doktorant(String name, Datum geburtsdatum, String email, int matrikelnr,
                     Studiengang studiengang, String fachgebiet, int personalnr, double gehalt){
        super(name, geburtsdatum, email, matrikelnr, studiengang);
        setFachgebiet(fachgebiet);
        setPersonalnr(personalnr);
        setGehalt(gehalt);
    }

    @Override
    public String getFachgebiet() {
        return this.fachgebiet;
    }

    @Override
    public void setFachgebiet(String pFachgebiet) {
        if (pFachgebiet == null){
            throw new IllegalArgumentException("Ungültiges Fachgebiet");
        }
        this.fachgebiet = pFachgebiet;
    }

    public void setPersonalnr(int pPersonalnr){
        if (pPersonalnr < 1000) {
            throw new IllegalArgumentException("Personalnummer ungültig!");
        }
        this.personalnr = pPersonalnr;
    }

    @Override
    public int getPersonalnr() {
        return this.personalnr;
    }

    @Override
    public double getGehalt() {
        return this.gehalt;
    }

    @Override
    public void setGehalt(double pGehalt) {
        if (pGehalt < 0){
            throw new IllegalArgumentException("Ungültiger Gehalt");
        }
        this.gehalt = pGehalt;
    }
}
