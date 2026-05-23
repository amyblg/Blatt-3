enum Studiengang {
    CS_BA("Bachelor Informatik"),
    CS_MA("Master Informatik"),
    CE_BA("Bachelor Computer Engineering"),
    CE_MA("Master Computer Engineering"),
    WI_BA("Bachelor Wirtschaftsinformatik"),
    WI_MA("Master Wirtschaftsinformatik");

    private final String displayName;

    Studiengang(String displayName) {this.displayName = displayName;}

    public String toString() {return displayName;}
}

public final class Student extends Person {
    private final int matrikelNummer;
    private Studiengang studiengang;
    private int semester;
    private final Leistungskonto leistungskonto;

    public Student(String name, Datum geburtsdatum, String email,
                   int matrikelNummer, Studiengang studiengang) {
        super(name, geburtsdatum, email, 10);
        if (matrikelNummer < 100000 || matrikelNummer > 999999) throw new IllegalArgumentException("Ungültige Matrikelnummer!");
        this.matrikelNummer = matrikelNummer;
        setStudiengang(studiengang);
        this.semester = 1;
        this.leistungskonto =  new Leistungskonto(this);
    }

    @Override   // überschreibt Person.info()
    public String info() {
        return this + "(" + super.info() + ", " + matrikelNummer + ", " + studiengang + ", " + semester + ". Semester"
                + (getAnzahlVeranstaltungen() > 0 ? ", Veranstaltungen: " + veranstaltungenAusgeben() : "")
                + ")";
    }

    public int getMatrikelNummer() {return matrikelNummer;}
    public Studiengang getStudiengang() {return studiengang;}
    public void setStudiengang(Studiengang studiengang) {
        if (studiengang == null) throw new IllegalArgumentException("Ungültiger Studiengang!");
        this.studiengang = studiengang;
    }
    public int getSemester() {return semester;}
    public void setSemester(int semester) {
        if (semester < this.semester) throw new IllegalArgumentException("Ungültiges Semester!");
        this.semester = semester;
    }
    public Leistungskonto getLeistungskonto() {return leistungskonto;}

    @Override
    public boolean veranstaltungHinzufuegen(Veranstaltung v) {
        if (super.veranstaltungHinzufuegen(v) && v.teilnehmerHinzufuegen(this)) {
            System.out.println(this + " zu " + v + " angemeldet.");
            return true;
        }
        return false;
    }

    @Override
    public void veranstaltungEntfernen(Veranstaltung v) {
        super.veranstaltungEntfernen(v);
        v.teilnehmerEntfernen(this);
        System.out.println(this + " von " + v + " abgemeldet.");
    }


}