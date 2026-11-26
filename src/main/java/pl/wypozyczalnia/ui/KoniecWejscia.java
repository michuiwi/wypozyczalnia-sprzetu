package pl.wypozyczalnia.ui;

/**
 * Zgłaszany, gdy strumień wejścia się skończył (np. Ctrl+D / Ctrl+Z).
 */
public class KoniecWejscia extends RuntimeException {

    public KoniecWejscia() {
        super("Koniec danych wejściowych");
    }
}
