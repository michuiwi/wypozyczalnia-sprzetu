package pl.wypozyczalnia.aplikacja;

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

import java.time.Clock;
import java.time.LocalDate;

/**
 * Przypadek użycia: wypożyczenie egzemplarza sprzętu przez klienta.
 */
public class WypozyczenieSprzetu {

    public static final int MAKSYMALNE_WYPRZEDZENIE_DNI = 30;

    private final RepozytoriumKlientow klienci;
    private final RepozytoriumSprzetu sprzet;
    private final KalkulatorOplat kalkulator;
    private final Clock zegar;

    public WypozyczenieSprzetu(RepozytoriumKlientow klienci, RepozytoriumSprzetu sprzet,
                               KalkulatorOplat kalkulator, Clock zegar) {
        this.klienci = klienci;
        this.sprzet = sprzet;
        this.kalkulator = kalkulator;
        this.zegar = zegar;
    }

    public PotwierdzenieWypozyczenia wypozycz(KlientId klientId, SprzetId sprzetId,
                                              LocalDate poczatek, int liczbaDni) {
        LocalDate dzis = LocalDate.now(zegar);
        if (poczatek.isBefore(dzis)) {
            throw new NaruszonaRegulaWypozyczenia("Wypożyczenie nie może zaczynać się w przeszłości");
        }
        if (poczatek.isAfter(dzis.plusDays(MAKSYMALNE_WYPRZEDZENIE_DNI))) {
            throw new NaruszonaRegulaWypozyczenia("Wypożyczenie można zaplanować najwyżej "
                    + MAKSYMALNE_WYPRZEDZENIE_DNI + " dni naprzód");
        }
        Klient klient = klienci.znajdz(klientId)
                .orElseThrow(() -> new ZasobNieIstnieje("Nie ma klienta " + klientId));
        Sprzet egzemplarz = sprzet.znajdz(sprzetId)
                .orElseThrow(() -> new ZasobNieIstnieje("Nie ma sprzętu " + sprzetId));
        int limitKategorii = egzemplarz.kategoria().maksymalnaLiczbaDni();
        if (liczbaDni > limitKategorii) {
            throw new NaruszonaRegulaWypozyczenia("Sprzęt kategorii " + egzemplarz.kategoria().nazwa()
                    + " można wypożyczyć najwyżej na " + limitKategorii + " dni");
        }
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
