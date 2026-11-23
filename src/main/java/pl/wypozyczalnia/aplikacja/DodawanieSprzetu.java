package pl.wypozyczalnia.aplikacja;

import pl.wypozyczalnia.domena.sprzet.FabrykaSprzetu;
import pl.wypozyczalnia.domena.sprzet.KategoriaSprzetu;
import pl.wypozyczalnia.domena.sprzet.RepozytoriumSprzetu;
import pl.wypozyczalnia.domena.sprzet.Sprzet;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

/**
 * Przypadek użycia: przyjęcie nowego egzemplarza sprzętu do wypożyczalni.
 */
public class DodawanieSprzetu {

    private final RepozytoriumSprzetu sprzet;
    private final FabrykaSprzetu fabryka;

    public DodawanieSprzetu(RepozytoriumSprzetu sprzet, FabrykaSprzetu fabryka) {
        this.sprzet = sprzet;
        this.fabryka = fabryka;
    }

    public Sprzet dodaj(KategoriaSprzetu kategoria, String nazwa) {
        return zapisz(fabryka.utworz(kategoria, nazwa));
    }

    public Sprzet dodaj(KategoriaSprzetu kategoria, String nazwa, Pieniadze stawkaDzienna) {
        return zapisz(fabryka.utworz(kategoria, nazwa, stawkaDzienna));
    }

    private Sprzet zapisz(Sprzet nowy) {
        sprzet.zapisz(nowy);
        return nowy;
    }
}
