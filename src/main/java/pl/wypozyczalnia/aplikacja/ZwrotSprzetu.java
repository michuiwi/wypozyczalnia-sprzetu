package pl.wypozyczalnia.aplikacja;

import pl.wypozyczalnia.aplikacja.zdarzenia.PublikatorZdarzen;
import pl.wypozyczalnia.domena.klient.BrakAktywnegoWypozyczenia;
import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.domena.klient.RepozytoriumKlientow;
import pl.wypozyczalnia.domena.klient.Wypozyczenie;
import pl.wypozyczalnia.domena.sprzet.RepozytoriumSprzetu;
import pl.wypozyczalnia.domena.sprzet.Sprzet;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.zdarzenia.NaliczonoKare;
import pl.wypozyczalnia.domena.zdarzenia.SprzetZwrocony;

import java.time.Clock;
import java.time.LocalDate;

/**
 * Przypadek użycia: zwrot sprzętu, naliczenie kary za spóźnienie
 * i skierowanie uszkodzonego sprzętu do serwisu.
 */
public class ZwrotSprzetu {

    private final RepozytoriumKlientow klienci;
    private final RepozytoriumSprzetu sprzet;
    private final Clock zegar;
    private final PublikatorZdarzen publikator;

    public ZwrotSprzetu(RepozytoriumKlientow klienci, RepozytoriumSprzetu sprzet, Clock zegar,
                        PublikatorZdarzen publikator) {
        this.klienci = klienci;
        this.sprzet = sprzet;
        this.zegar = zegar;
        this.publikator = publikator;
    }

    public PodsumowanieZwrotu zwroc(SprzetId sprzetId, LocalDate dataZwrotu, boolean uszkodzony) {
        if (dataZwrotu.isAfter(LocalDate.now(zegar))) {
            throw new NaruszonaRegulaWypozyczenia("Data zwrotu nie może być z przyszłości");
        }
        Sprzet egzemplarz = Wyszukiwanie.wymagaj(sprzet, sprzetId, "sprzętu");
        Klient klient = klienci.znajdzWypozyczajacego(sprzetId)
                .orElseThrow(() -> new BrakAktywnegoWypozyczenia("Sprzęt " + sprzetId + " nie jest wypożyczony"));

        Wypozyczenie wypozyczenie = klient.zwroc(sprzetId, dataZwrotu);
        if (uszkodzony) {
            egzemplarz.zwrocUszkodzony();
        } else {
            egzemplarz.zwrocSprawny();
        }
        klienci.zapisz(klient);
        sprzet.zapisz(egzemplarz);
        publikator.publikuj(new SprzetZwrocony(klient.id(), sprzetId, uszkodzony));
        if (!wypozyczenie.kara().czyZero()) {
            publikator.publikuj(new NaliczonoKare(klient.id(), klient.email(),
                    wypozyczenie.kara(), klient.zadluzenie()));
        }
        return new PodsumowanieZwrotu(klient.id(), sprzetId, wypozyczenie.kara(),
                klient.zadluzenie(), egzemplarz.status());
    }
}
