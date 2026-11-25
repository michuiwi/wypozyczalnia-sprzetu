package pl.wypozyczalnia.aplikacja;

import pl.wypozyczalnia.aplikacja.reguly.RegulaWniosku;
import pl.wypozyczalnia.aplikacja.reguly.WniosekOWypozyczenie;
import pl.wypozyczalnia.domena.cennik.KalkulatorOplat;
import pl.wypozyczalnia.domena.cennik.KontekstCeny;
import pl.wypozyczalnia.domena.cennik.Wycena;
import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.klient.OkresWypozyczenia;
import pl.wypozyczalnia.domena.klient.RepozytoriumKlientow;
import pl.wypozyczalnia.domena.klient.Wypozyczenie;
import pl.wypozyczalnia.domena.sprzet.RepozytoriumSprzetu;
import pl.wypozyczalnia.domena.sprzet.Sprzet;
import pl.wypozyczalnia.domena.sprzet.SprzetId;

import java.time.LocalDate;

/**
 * Przypadek użycia: wypożyczenie egzemplarza sprzętu przez klienta.
 */
public class WypozyczenieSprzetu {

    private final RepozytoriumKlientow klienci;
    private final RepozytoriumSprzetu sprzet;
    private final KalkulatorOplat kalkulator;
    private final RegulaWniosku reguly;

    public WypozyczenieSprzetu(RepozytoriumKlientow klienci, RepozytoriumSprzetu sprzet,
                               KalkulatorOplat kalkulator, RegulaWniosku reguly) {
        this.klienci = klienci;
        this.sprzet = sprzet;
        this.kalkulator = kalkulator;
        this.reguly = reguly;
    }

    public PotwierdzenieWypozyczenia wypozycz(KlientId klientId, SprzetId sprzetId,
                                              LocalDate poczatek, int liczbaDni) {
        Klient klient = klienci.znajdz(klientId)
                .orElseThrow(() -> new ZasobNieIstnieje("Nie ma klienta " + klientId));
        Sprzet egzemplarz = sprzet.znajdz(sprzetId)
                .orElseThrow(() -> new ZasobNieIstnieje("Nie ma sprzętu " + sprzetId));
        reguly.sprawdz(new WniosekOWypozyczenie(poczatek, liczbaDni, egzemplarz.kategoria()));
        OkresWypozyczenia okres = OkresWypozyczenia.od(poczatek, liczbaDni);
        Wycena wycena = kalkulator.wycen(new KontekstCeny(
                egzemplarz.stawkaDzienna(), liczbaDni, klient.liczbaZakonczonychWypozyczen()));

        klient.sprawdzMozliwoscWypozyczenia();
        egzemplarz.wypozycz();
        Wypozyczenie wypozyczenie = klient.wypozycz(sprzetId, okres, egzemplarz.stawkaDzienna(), wycena.kwota());
        sprzet.zapisz(egzemplarz);
        klienci.zapisz(klient);
        return new PotwierdzenieWypozyczenia(wypozyczenie.id(), sprzetId, okres, wycena);
    }
}
