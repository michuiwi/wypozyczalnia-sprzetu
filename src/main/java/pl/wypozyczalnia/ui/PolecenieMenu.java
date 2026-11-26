package pl.wypozyczalnia.ui;

/**
 * Jedna opcja menu konsoli (wzorzec Polecenie).
 * Nową opcję dodaje się jako nową klasę, bez zmiany pętli menu.
 */
public interface PolecenieMenu {

    String opis();

    void wykonaj();
}
