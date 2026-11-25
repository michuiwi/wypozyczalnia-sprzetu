package pl.wypozyczalnia.aplikacja;

import pl.wypozyczalnia.domena.sprzet.RepozytoriumSprzetu;
import pl.wypozyczalnia.domena.sprzet.Sprzet;
import pl.wypozyczalnia.domena.sprzet.SprzetId;

/**
 * Przypadek użycia: zakończenie naprawy sprzętu i przywrócenie go do wypożyczania.
 */
public class ObslugaSerwisu {

    private final RepozytoriumSprzetu sprzet;

    public ObslugaSerwisu(RepozytoriumSprzetu sprzet) {
        this.sprzet = sprzet;
    }

    public Sprzet zakonczSerwis(SprzetId sprzetId) {
        Sprzet egzemplarz = sprzet.znajdz(sprzetId)
                .orElseThrow(() -> new ZasobNieIstnieje("Nie ma sprzętu " + sprzetId));
        egzemplarz.zakonczSerwis();
        sprzet.zapisz(egzemplarz);
        return egzemplarz;
    }
}
