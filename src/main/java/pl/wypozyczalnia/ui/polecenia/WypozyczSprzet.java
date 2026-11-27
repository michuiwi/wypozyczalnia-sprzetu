package pl.wypozyczalnia.ui.polecenia;

import pl.wypozyczalnia.aplikacja.PotwierdzenieWypozyczenia;
import pl.wypozyczalnia.aplikacja.PrzegladWypozyczalni;
import pl.wypozyczalnia.aplikacja.WypozyczenieSprzetu;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.klient.OkresWypozyczenia;
import pl.wypozyczalnia.domena.sprzet.Sprzet;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.ui.CzytnikDanych;
import pl.wypozyczalnia.ui.PolecenieMenu;

import java.io.PrintStream;
import java.time.Clock;
import java.time.LocalDate;

public class WypozyczSprzet implements PolecenieMenu {

    private final CzytnikDanych czytnik;
    private final PrintStream wyjscie;
    private final PrzegladWypozyczalni przeglad;
    private final WypozyczenieSprzetu wypozyczenie;
    private final Clock zegar;

    public WypozyczSprzet(CzytnikDanych czytnik, PrintStream wyjscie, PrzegladWypozyczalni przeglad,
                          WypozyczenieSprzetu wypozyczenie, Clock zegar) {
        this.czytnik = czytnik;
        this.wyjscie = wyjscie;
        this.przeglad = przeglad;
        this.wypozyczenie = wypozyczenie;
        this.zegar = zegar;
    }

    @Override
    public String opis() {
        return "Wypożycz sprzęt";
    }

    @Override
    public void wykonaj() {
        for (Sprzet s : przeglad.dostepnySprzet()) {
            wyjscie.printf("  %-6s %-32s %10s/dzień  (maks. %d dni)%n", s.id(), s.nazwa(),
                    s.stawkaDzienna(), s.kategoria().maksymalnaLiczbaDni());
        }
        KlientId klientId = new KlientId(czytnik.tekst("Identyfikator klienta (np. K-1)"));
        SprzetId sprzetId = new SprzetId(czytnik.tekst("Identyfikator sprzętu (np. ROW-1)"));
        LocalDate poczatek = czytnik.data("Data odbioru", LocalDate.now(zegar));
        int dni = czytnik.liczba("Liczba dni", 1, OkresWypozyczenia.MAKSYMALNA_LICZBA_DNI);
        PotwierdzenieWypozyczenia p = wypozyczenie.wypozycz(klientId, sprzetId, poczatek, dni);
        wyjscie.println("Wypożyczono " + p.sprzetId() + " (" + p.id() + ") na okres " + p.okres());
        wyjscie.println("Opłata: " + p.wycena().kwota() + " – " + p.wycena().zastosowanaPolityka());
    }
}
