package pl.wypozyczalnia.ui.polecenia;

import pl.wypozyczalnia.aplikacja.PrzegladWypozyczalni;
import pl.wypozyczalnia.aplikacja.SplataZadluzenia;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;
import pl.wypozyczalnia.ui.CzytnikDanych;
import pl.wypozyczalnia.ui.PolecenieMenu;

import java.io.PrintStream;

public class SplacZadluzenie implements PolecenieMenu {

    private final CzytnikDanych czytnik;
    private final PrintStream wyjscie;
    private final PrzegladWypozyczalni przeglad;
    private final SplataZadluzenia splata;

    public SplacZadluzenie(CzytnikDanych czytnik, PrintStream wyjscie, PrzegladWypozyczalni przeglad,
                           SplataZadluzenia splata) {
        this.czytnik = czytnik;
        this.wyjscie = wyjscie;
        this.przeglad = przeglad;
        this.splata = splata;
    }

    @Override
    public String opis() {
        return "Spłać zadłużenie klienta";
    }

    @Override
    public void wykonaj() {
        KlientId klientId = new KlientId(czytnik.tekst("Identyfikator klienta"));
        wyjscie.println("Aktualne zadłużenie: " + przeglad.klient(klientId).zadluzenie());
        Pieniadze kwota = Pieniadze.zl(czytnik.tekst("Kwota wpłaty w zł"));
        Pieniadze pozostalo = splata.splac(klientId, kwota);
        wyjscie.println(pozostalo.czyZero()
                ? "Zadłużenie spłacone – klient może znów wypożyczać."
                : "Pozostało do spłaty: " + pozostalo);
    }
}
