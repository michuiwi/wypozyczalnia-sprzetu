package pl.wypozyczalnia.ui.polecenia;

import pl.wypozyczalnia.aplikacja.RejestracjaKlienta;
import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.ui.CzytnikDanych;
import pl.wypozyczalnia.ui.PolecenieMenu;

import java.io.PrintStream;

public class ZarejestrujKlienta implements PolecenieMenu {

    private final CzytnikDanych czytnik;
    private final PrintStream wyjscie;
    private final RejestracjaKlienta rejestracja;

    public ZarejestrujKlienta(CzytnikDanych czytnik, PrintStream wyjscie, RejestracjaKlienta rejestracja) {
        this.czytnik = czytnik;
        this.wyjscie = wyjscie;
        this.rejestracja = rejestracja;
    }

    @Override
    public String opis() {
        return "Zarejestruj klienta";
    }

    @Override
    public void wykonaj() {
        String imieNazwisko = czytnik.tekst("Imię i nazwisko");
        String email = czytnik.tekst("E-mail");
        Klient klient = rejestracja.zarejestruj(imieNazwisko, email);
        wyjscie.println("Zarejestrowano klienta " + klient.id());
    }
}
