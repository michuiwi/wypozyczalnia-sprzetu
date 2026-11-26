package pl.wypozyczalnia.ui.polecenia;

import pl.wypozyczalnia.aplikacja.PrzegladWypozyczalni;
import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.klient.Wypozyczenie;
import pl.wypozyczalnia.ui.CzytnikDanych;
import pl.wypozyczalnia.ui.PolecenieMenu;

import java.io.PrintStream;

public class SzczegolyKlienta implements PolecenieMenu {

    private final CzytnikDanych czytnik;
    private final PrintStream wyjscie;
    private final PrzegladWypozyczalni przeglad;

    public SzczegolyKlienta(CzytnikDanych czytnik, PrintStream wyjscie, PrzegladWypozyczalni przeglad) {
        this.czytnik = czytnik;
        this.wyjscie = wyjscie;
        this.przeglad = przeglad;
    }

    @Override
    public String opis() {
        return "Szczegóły klienta";
    }

    @Override
    public void wykonaj() {
        Klient k = przeglad.klient(new KlientId(czytnik.tekst("Identyfikator klienta")));
        wyjscie.println(k.id() + "  " + k.imieNazwisko() + "  <" + k.email() + ">");
        wyjscie.println("Zadłużenie: " + k.zadluzenie() + (k.czyZablokowany() ? " (ZABLOKOWANY)" : ""));
        wyjscie.println("Zakończone wypożyczenia: " + k.liczbaZakonczonychWypozyczen());
        for (Wypozyczenie w : k.wypozyczenia()) {
            wyjscie.printf("  %-8s %-6s %s  opłata %s  %s%n", w.id(), w.sprzetId(), w.okres(), w.oplata(),
                    w.czyAktywne() ? "AKTYWNE" : "zwrot " + w.dataZwrotu().orElseThrow() + ", kara " + w.kara());
        }
    }
}
