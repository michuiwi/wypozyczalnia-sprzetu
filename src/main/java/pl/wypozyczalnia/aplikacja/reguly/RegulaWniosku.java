package pl.wypozyczalnia.aplikacja.reguly;

/**
 * Ogniwo łańcucha reguł sprawdzanych przed wypożyczeniem (wzorzec Łańcuch zobowiązań).
 * Każda reguła sprawdza jeden warunek i przekazuje wniosek dalej.
 * Nową regułę dodaje się jako nową klasę, bez zmiany przypadku użycia.
 */
public abstract class RegulaWniosku {

    private RegulaWniosku nastepna;

    /**
     * Dołącza kolejną regułę i zwraca ją, aby można było budować łańcuch płynnie.
     */
    public RegulaWniosku potem(RegulaWniosku nastepna) {
        this.nastepna = nastepna;
        return nastepna;
    }

    public final void sprawdz(WniosekOWypozyczenie wniosek) {
        sprawdzRegule(wniosek);
        if (nastepna != null) {
            nastepna.sprawdz(wniosek);
        }
    }

    protected abstract void sprawdzRegule(WniosekOWypozyczenie wniosek);
}
