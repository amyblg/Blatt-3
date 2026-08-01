import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class Leistungskonto {
    private final Student inhaber;
    private Leistung[] leistungen;
    private int anzahlLeistungen;

    public Leistungskonto(Student inhaber) {
        if (inhaber == null) throw new IllegalArgumentException("Ungültiger Inhaber!");
        this.inhaber = inhaber;
        this.leistungen = new Leistung[50];
        this.anzahlLeistungen = 0;
    }

    @Override   // überschreibt die vorhandene Methode aus Object.toString()
    public String toString() { return "Leistungskonto " + inhaber; }

    // keine Override, da die Methode hier erst deiniert wird und nichts überschreibt
    public String info() { return this + ":\n" + leistungenAusgeben(); }

    public Student getInhaber() { return inhaber; }

    public int leistungSuchen(Leistung l) {
        for (int i = 0; i < anzahlLeistungen; i++) {
            if (leistungen[i] == l) {
                return i;
            }
        }
        return -1;
    }

    public boolean leistungHinzufuegen(Leistung l) {
        if (l == null || inhaber != l.getPruefling()) throw new IllegalArgumentException("Ungültige Leistung!");
        if (leistungSuchen(l) != -1) {
            System.out.println(this + ": " + l + " bereits enthalten.");
            return false;
        }
        if (anzahlLeistungen >= leistungen.length) {
            System.out.println(this + ": maximale Anzahl Leistungen erreicht.");
            return false;
        }
        leistungen[anzahlLeistungen] = l;
        anzahlLeistungen++;
        return true;
    }

    public String leistungenAusgeben() {
        String ergebnis = "";
        for (int i = 0; i < anzahlLeistungen; i++) {
            ergebnis += "  " + leistungen[i];

            if (i < anzahlLeistungen - 1) ergebnis += "\n";
        }
        return ergebnis;
    }

    //Sortierungsaufgabe
    public void sortiertAusgeben(Comparator<Leistung> comparator){
        List<Leistung> sortierteLeistungen = new ArrayList<>();
        for (int i = 0; i < anzahlLeistungen; i++) {
            sortierteLeistungen.add(leistungen[i]); //Leistungen der Liste übertragen in neue Liste
        }
        // Sortieren mit Comparator:
        sortierteLeistungen.sort(comparator);
        // Ausgeben:
        for (Leistung l : sortierteLeistungen) {
            System.out.println(l);
        }
    }
}