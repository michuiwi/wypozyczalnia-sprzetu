package pl.wypozyczalnia.ui;

import pl.wypozyczalnia.aplikacja.ZasobNieIstnieje;
import pl.wypozyczalnia.domena.wspolne.WyjatekDomenowy;

import java.io.PrintStream;
import java.util.List;

/**
 * Tekstowy interfejs wypożyczalni: wyświetla menu i uruchamia wybrane polecenie.
 * Błędy biznesowe są pokazywane użytkownikowi, a aplikacja działa dalej.
 */
public class KonsolaWypozyczalni {

    private final CzytnikDanych czytnik;
    private final PrintStream wyjscie;
    private final List<PolecenieMenu> polecenia;

    public KonsolaWypozyczalni(CzytnikDanych czytnik, PrintStream wyjscie, List<PolecenieMenu> polecenia) {
        this.czytnik = czytnik;
        this.wyjscie = wyjscie;
        this.polecenia = List.copyOf(polecenia);
    }

    public void uruchom() {
        wyjscie.println("=== Wypożyczalnia sprzętu sportowego ===");
        while (true) {
            wypiszMenu();
            int wybor = czytnik.liczba("Wybierz opcję", 0, polecenia.size());
            if (wybor == 0) {
                wyjscie.println("Do widzenia!");
                return;
            }
            wykonaj(polecenia.get(wybor - 1));
        }
    }

    private void wypiszMenu() {
        wyjscie.println();
        for (int i = 0; i < polecenia.size(); i++) {
            wyjscie.println((i + 1) + ". " + polecenia.get(i).opis());
        }
        wyjscie.println("0. Wyjście");
    }

    private void wykonaj(PolecenieMenu polecenie) {
        try {
            polecenie.wykonaj();
        } catch (WyjatekDomenowy | ZasobNieIstnieje e) {
            wyjscie.println("Błąd: " + e.getMessage());
        }
    }
}
