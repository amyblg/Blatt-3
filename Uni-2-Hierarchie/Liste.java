public class Liste<T> {
    private Object[] elemente;
    private int anzahl;

    public Liste(int maxGroesse){
        elemente = new Object[maxGroesse];
        anzahl = 0;
    }

    public void hinzufuegen(T pElement){
        if (anzahl >= elemente.length){
            Object[] neu = new Object[elemente.length * 2];
            for (int i = 0; i < elemente.length; i++){
                neu[i] = elemente[i];
            }
            elemente = neu;
        }
        elemente[anzahl] = pElement;
        anzahl++;
    }

    public void entfernen(T pElement){
        for (int i = 0; i < anzahl; i++){
            if (elemente[i] == pElement){
                elemente[i] = elemente[anzahl-1];
                elemente[anzahl] = null;
                anzahl--;
                return;
            }
        }
        throw new IllegalArgumentException("Element nicht gefunden!");
    }

    public T get(int index){
        return (T) elemente[index];
    }

    public int getAnzahl(){
        return anzahl;
    }

    public String ausgeben(){
        String ergebnis = "";
        for (int i = 0; i < anzahl; i++) {
            if (i > 0) ergebnis += ", ";
            ergebnis += elemente[i];
        }
        return ergebnis;
    }

    public int suchen(T pElement) {
        for (int i = 0; i < anzahl; i++) {
            if (elemente[i] == pElement) return i;
        }
        return -1;
    }
}
