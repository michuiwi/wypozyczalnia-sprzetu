package pl.wypozyczalnia.aplikacja;

import pl.wypozyczalnia.aplikacja.zdarzenia.PublikatorZdarzen;
import pl.wypozyczalnia.domena.sprzet.RepozytoriumSprzetu;
import pl.wypozyczalnia.domena.sprzet.Sprzet;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.zdarzenia.SerwisZakonczony;

/**
 * Przypadek użycia: zakończenie naprawy sprzętu i przywrócenie go do wypożyczania.
 */
public class ObslugaSerwisu {

    private final RepozytoriumSprzetu sprzet;
    private final PublikatorZdarzen publikator;

    public ObslugaSerwisu(RepozytoriumSprzetu sprzet, PublikatorZdarzen publikator) {
        this.sprzet = sprzet;
        this.publikator = publikator;
    }

    public Sprzet zakonczSerwis(SprzetId sprzetId) {
        Sprzet egzemplarz = Wyszukiwanie.wymagaj(sprzet, sprzetId, "sprzętu");
        egzemplarz.zakonczSerwis();
        sprzet.zapisz(egzemplarz);
        publikator.publikuj(new SerwisZakonczony(sprzetId));
        return egzemplarz;
    }
}
