package pl.wypozyczalnia.ui.polecenia;

import pl.wypozyczalnia.aplikacja.PrzegladWypozyczalni;
import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.ui.PolecenieMenu;

import java.io.PrintStream;

public class PokazKlientow implements PolecenieMenu {

    private final PrintStream wyjscie;
    private final PrzegladWypozyczalni przeglad;

    public PokazKlientow(PrintStream wyjscie, PrzegladWypozyczalni przeglad) {
        this.wyjscie = wyjscie;
        this.przeglad = przeglad;
    }

    @Override
    public String opis() {
        return "Lista klientów";
    }

    @Override
    public void wykonaj() {
        for (Klient k : przeglad.klienci()) {
            wyjscie.printf("  %-5s %-22s %-24s aktywne: %d  zadłużenie: %s%n", k.id(),
                    k.imieNazwisko(), k.email(), k.aktywneWypozyczenia().size(), k.zadluzenie());
        }
    }
}
