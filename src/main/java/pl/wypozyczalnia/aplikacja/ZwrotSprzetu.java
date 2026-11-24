package pl.wypozyczalnia.aplikacja;

import pl.wypozyczalnia.domena.klient.BrakAktywnegoWypozyczenia;
import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.domena.klient.RepozytoriumKlientow;
import pl.wypozyczalnia.domena.klient.Wypozyczenie;
import pl.wypozyczalnia.domena.sprzet.RepozytoriumSprzetu;
import pl.wypozyczalnia.domena.sprzet.Sprzet;
import pl.wypozyczalnia.domena.sprzet.SprzetId;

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

    public ZwrotSprzetu(RepozytoriumKlientow klienci, RepozytoriumSprzetu sprzet, Clock zegar) {
        this.klienci = klienci;
        this.sprzet = sprzet;
        this.zegar = zegar;
    }

    public PodsumowanieZwrotu zwroc(SprzetId sprzetId, LocalDate dataZwrotu, boolean uszkodzony) {
        if (dataZwrotu.isAfter(LocalDate.now(zegar))) {
            throw new NaruszonaRegulaWypozyczenia("Data zwrotu nie może być z przyszłości");
        }
        Sprzet egzemplarz = sprzet.znajdz(sprzetId)
                .orElseThrow(() -> new ZasobNieIstnieje("Nie ma sprzętu " + sprzetId));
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
        return new PodsumowanieZwrotu(klient.id(), sprzetId, wypozyczenie.kara(),
                klient.zadluzenie(), egzemplarz.status());
    }
}
