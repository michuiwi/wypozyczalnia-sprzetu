package pl.wypozyczalnia.ui.polecenia;

import pl.wypozyczalnia.aplikacja.DodawanieSprzetu;
import pl.wypozyczalnia.domena.sprzet.KategoriaSprzetu;
import pl.wypozyczalnia.domena.sprzet.Sprzet;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;
import pl.wypozyczalnia.ui.CzytnikDanych;
import pl.wypozyczalnia.ui.PolecenieMenu;

import java.io.PrintStream;

public class DodajSprzet implements PolecenieMenu {

    private final CzytnikDanych czytnik;
    private final PrintStream wyjscie;
    private final DodawanieSprzetu dodawanie;

    public DodajSprzet(CzytnikDanych czytnik, PrintStream wyjscie, DodawanieSprzetu dodawanie) {
        this.czytnik = czytnik;
        this.wyjscie = wyjscie;
        this.dodawanie = dodawanie;
    }

    @Override
    public String opis() {
        return "Dodaj sprzęt";
    }

    @Override
    public void wykonaj() {
        KategoriaSprzetu[] kategorie = KategoriaSprzetu.values();
        for (int i = 0; i < kategorie.length; i++) {
            wyjscie.printf("  %d. %s (domyślnie %s/dzień)%n", i + 1, kategorie[i].nazwa(),
                    kategorie[i].domyslnaStawkaDzienna());
        }
        KategoriaSprzetu kategoria = kategorie[czytnik.liczba("Kategoria", 1, kategorie.length) - 1];
        String nazwa = czytnik.tekst("Nazwa sprzętu");
        String stawka = czytnik.tekstLubDomyslny("Stawka dzienna w zł (Enter = domyślna)", "");
        Sprzet nowy = stawka.isEmpty()
                ? dodawanie.dodaj(kategoria, nazwa)
                : dodawanie.dodaj(kategoria, nazwa, Pieniadze.zl(stawka));
        wyjscie.println("Dodano sprzęt " + nowy.id() + " ze stawką " + nowy.stawkaDzienna());
    }
}
