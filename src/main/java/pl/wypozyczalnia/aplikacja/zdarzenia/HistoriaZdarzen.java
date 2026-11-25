package pl.wypozyczalnia.aplikacja.zdarzenia;

import java.util.List;

/**
 * Odczyt ostatnich zdarzeń – interfejs użytkownika nie musi znać implementacji dziennika.
 */
public interface HistoriaZdarzen {

    List<String> wpisy();
}
