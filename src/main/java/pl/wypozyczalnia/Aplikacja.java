package pl.wypozyczalnia;

import pl.wypozyczalnia.aplikacja.DodawanieSprzetu;
import pl.wypozyczalnia.aplikacja.ObslugaSerwisu;
import pl.wypozyczalnia.aplikacja.PrzegladWypozyczalni;
import pl.wypozyczalnia.aplikacja.RejestracjaKlienta;
import pl.wypozyczalnia.aplikacja.SplataZadluzenia;
import pl.wypozyczalnia.aplikacja.WypozyczenieSprzetu;
import pl.wypozyczalnia.aplikacja.ZwrotSprzetu;
import pl.wypozyczalnia.aplikacja.reguly.RegulyWniosku;
import pl.wypozyczalnia.aplikacja.zdarzenia.SynchronicznyPublikatorZdarzen;
import pl.wypozyczalnia.domena.cennik.KalkulatorOplat;
import pl.wypozyczalnia.domena.sprzet.FabrykaSprzetu;
import pl.wypozyczalnia.domena.zdarzenia.NaliczonoKare;
import pl.wypozyczalnia.domena.zdarzenia.ZdarzenieDomenowe;
import pl.wypozyczalnia.infrastruktura.DaneStartowe;
import pl.wypozyczalnia.infrastruktura.DziennikZdarzen;
import pl.wypozyczalnia.infrastruktura.PowiadomieniaOKarach;
import pl.wypozyczalnia.infrastruktura.RepozytoriumKlientowWPamieci;
import pl.wypozyczalnia.infrastruktura.RepozytoriumSprzetuWPamieci;
import pl.wypozyczalnia.ui.CzytnikDanych;
import pl.wypozyczalnia.ui.KoniecWejscia;
import pl.wypozyczalnia.ui.KonsolaWypozyczalni;
import pl.wypozyczalnia.ui.polecenia.DodajSprzet;
import pl.wypozyczalnia.ui.polecenia.PokazDziennik;
import pl.wypozyczalnia.ui.polecenia.PokazKlientow;
import pl.wypozyczalnia.ui.polecenia.PokazSprzet;
import pl.wypozyczalnia.ui.polecenia.SplacZadluzenie;
import pl.wypozyczalnia.ui.polecenia.SzczegolyKlienta;
import pl.wypozyczalnia.ui.polecenia.WypozyczSprzet;
import pl.wypozyczalnia.ui.polecenia.ZakonczSerwis;
import pl.wypozyczalnia.ui.polecenia.ZarejestrujKlienta;
import pl.wypozyczalnia.ui.polecenia.ZwrocSprzet;

import java.io.Console;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.time.Clock;
import java.util.List;
import java.util.Scanner;

/**
 * Punkt startowy i miejsce składania aplikacji (composition root).
 * Wszystkie obiekty są tworzone i łączone ręcznie, bez kontenera wstrzykiwania zależności.
 */
public final class Aplikacja {

    private Aplikacja() {
    }

    public static void main(String[] args) {
        Clock zegar = Clock.systemDefaultZone();
        PrintStream wyjscie = System.out;

        RepozytoriumKlientowWPamieci klienci = new RepozytoriumKlientowWPamieci();
        RepozytoriumSprzetuWPamieci sprzet = new RepozytoriumSprzetuWPamieci();
        FabrykaSprzetu fabryka = new FabrykaSprzetu();
        DaneStartowe.zaladuj(klienci, sprzet, fabryka, zegar);

        SynchronicznyPublikatorZdarzen publikator = new SynchronicznyPublikatorZdarzen();
        DziennikZdarzen dziennik = new DziennikZdarzen(50, zegar);
        publikator.subskrybuj(ZdarzenieDomenowe.class, dziennik);
        publikator.subskrybuj(NaliczonoKare.class, new PowiadomieniaOKarach(wyjscie));

        PrzegladWypozyczalni przeglad = new PrzegladWypozyczalni(klienci, sprzet);
        WypozyczenieSprzetu wypozyczenie = new WypozyczenieSprzetu(klienci, sprzet,
                KalkulatorOplat.zDomyslnymiPolitykami(), RegulyWniosku.standardowe(zegar), publikator);

        CzytnikDanych czytnik = new CzytnikDanych(new Scanner(System.in, kodowanieKonsoli()), wyjscie);
        KonsolaWypozyczalni konsola = new KonsolaWypozyczalni(czytnik, wyjscie, List.of(
                new PokazSprzet(wyjscie, przeglad),
                new PokazKlientow(wyjscie, przeglad),
                new ZarejestrujKlienta(czytnik, wyjscie, new RejestracjaKlienta(klienci)),
                new DodajSprzet(czytnik, wyjscie, new DodawanieSprzetu(sprzet, fabryka)),
                new WypozyczSprzet(czytnik, wyjscie, przeglad, wypozyczenie, zegar),
                new ZwrocSprzet(czytnik, wyjscie, new ZwrotSprzetu(klienci, sprzet, zegar, publikator), zegar),
                new ZakonczSerwis(czytnik, wyjscie, new ObslugaSerwisu(sprzet, publikator)),
                new SplacZadluzenie(czytnik, wyjscie, przeglad, new SplataZadluzenia(klienci)),
                new SzczegolyKlienta(czytnik, wyjscie, przeglad),
                new PokazDziennik(wyjscie, dziennik)));
        try {
            konsola.uruchom();
        } catch (KoniecWejscia e) {
            wyjscie.println();
            wyjscie.println("Zakończono – brak dalszych danych wejściowych.");
        }
    }

    private static Charset kodowanieKonsoli() {
        Console konsola = System.console();
        return konsola != null ? konsola.charset() : Charset.defaultCharset();
    }
}
