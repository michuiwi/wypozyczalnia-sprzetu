package pl.wypozyczalnia.ui.polecenia;

import pl.wypozyczalnia.aplikacja.ObslugaSerwisu;
import pl.wypozyczalnia.domena.sprzet.Sprzet;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.ui.CzytnikDanych;
import pl.wypozyczalnia.ui.PolecenieMenu;

import java.io.PrintStream;

public class ZakonczSerwis implements PolecenieMenu {

    private final CzytnikDanych czytnik;
    private final PrintStream wyjscie;
    private final ObslugaSerwisu serwis;

    public ZakonczSerwis(CzytnikDanych czytnik, PrintStream wyjscie, ObslugaSerwisu serwis) {
        this.czytnik = czytnik;
        this.wyjscie = wyjscie;
        this.serwis = serwis;
    }

    @Override
    public String opis() {
        return "Zakończ serwis sprzętu";
    }

    @Override
    public void wykonaj() {
        SprzetId sprzetId = new SprzetId(czytnik.tekst("Identyfikator sprzętu po naprawie"));
        Sprzet naprawiony = serwis.zakonczSerwis(sprzetId);
        wyjscie.println("Sprzęt " + naprawiony.id() + " jest znów " + naprawiony.status().opis());
    }
}
