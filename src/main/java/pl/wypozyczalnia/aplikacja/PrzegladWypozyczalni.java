package pl.wypozyczalnia.aplikacja;

import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.klient.RepozytoriumKlientow;
import pl.wypozyczalnia.domena.sprzet.RepozytoriumSprzetu;
import pl.wypozyczalnia.domena.sprzet.Sprzet;

import java.util.List;

/**
 * Zapytania tylko do odczytu, z których korzysta interfejs użytkownika.
 */
public class PrzegladWypozyczalni {

    private final RepozytoriumKlientow klienci;
    private final RepozytoriumSprzetu sprzet;

    public PrzegladWypozyczalni(RepozytoriumKlientow klienci, RepozytoriumSprzetu sprzet) {
        this.klienci = klienci;
        this.sprzet = sprzet;
    }

    public List<Sprzet> calySprzet() {
        return sprzet.wszystkie();
    }

    public List<Sprzet> dostepnySprzet() {
        return sprzet.znajdzDostepne();
    }

    public List<Klient> klienci() {
        return klienci.wszystkie();
    }

    public Klient klient(KlientId id) {
        return klienci.znajdz(id)
                .orElseThrow(() -> new ZasobNieIstnieje("Nie ma klienta " + id));
    }
}
