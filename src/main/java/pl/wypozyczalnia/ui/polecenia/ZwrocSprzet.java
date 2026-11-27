package pl.wypozyczalnia.ui.polecenia;

import pl.wypozyczalnia.aplikacja.PodsumowanieZwrotu;
import pl.wypozyczalnia.aplikacja.ZwrotSprzetu;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.ui.CzytnikDanych;
import pl.wypozyczalnia.ui.PolecenieMenu;

import java.io.PrintStream;
import java.time.Clock;
import java.time.LocalDate;

public class ZwrocSprzet implements PolecenieMenu {

    private final CzytnikDanych czytnik;
    private final PrintStream wyjscie;
    private final ZwrotSprzetu zwrot;
    private final Clock zegar;

    public ZwrocSprzet(CzytnikDanych czytnik, PrintStream wyjscie, ZwrotSprzetu zwrot, Clock zegar) {
        this.czytnik = czytnik;
        this.wyjscie = wyjscie;
        this.zwrot = zwrot;
        this.zegar = zegar;
    }

    @Override
    public String opis() {
        return "Zwróć sprzęt";
    }

    @Override
    public void wykonaj() {
        SprzetId sprzetId = new SprzetId(czytnik.tekst("Identyfikator zwracanego sprzętu"));
        LocalDate data = czytnik.data("Data zwrotu", LocalDate.now(zegar));
        boolean uszkodzony = czytnik.takNie("Czy sprzęt jest uszkodzony");
        PodsumowanieZwrotu z = zwrot.zwroc(sprzetId, data, uszkodzony);
        wyjscie.println("Zwrócono " + z.sprzetId() + " od klienta " + z.klientId()
                + ". Status sprzętu: " + z.statusSprzetu().opis());
        if (!z.kara().czyZero()) {
            wyjscie.println("Kara za spóźnienie: " + z.kara() + ", zadłużenie klienta: " + z.zadluzenieKlienta());
        }
    }
}
