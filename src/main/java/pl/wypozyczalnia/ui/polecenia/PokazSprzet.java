package pl.wypozyczalnia.ui.polecenia;

import pl.wypozyczalnia.aplikacja.PrzegladWypozyczalni;
import pl.wypozyczalnia.domena.sprzet.Sprzet;
import pl.wypozyczalnia.ui.PolecenieMenu;

import java.io.PrintStream;

public class PokazSprzet implements PolecenieMenu {

    private final PrintStream wyjscie;
    private final PrzegladWypozyczalni przeglad;

    public PokazSprzet(PrintStream wyjscie, PrzegladWypozyczalni przeglad) {
        this.wyjscie = wyjscie;
        this.przeglad = przeglad;
    }

    @Override
    public String opis() {
        return "Lista sprzętu";
    }

    @Override
    public void wykonaj() {
        for (Sprzet s : przeglad.calySprzet()) {
            wyjscie.printf("  %-6s %-32s %-18s %10s/dzień  %s%n", s.id(), s.nazwa(),
                    s.kategoria().nazwa(), s.stawkaDzienna(), s.status().opis());
        }
    }
}
