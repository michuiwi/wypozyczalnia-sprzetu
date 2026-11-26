package pl.wypozyczalnia.infrastruktura;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.sprzet.FabrykaSprzetu;
import pl.wypozyczalnia.domena.sprzet.SprzetId;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class DaneStartoweTest {

    private final RepozytoriumKlientowWPamieci klienci = new RepozytoriumKlientowWPamieci();
    private final RepozytoriumSprzetuWPamieci sprzet = new RepozytoriumSprzetuWPamieci();

    @Test
    @DisplayName("Dane startowe zawierają stałą klientkę i przeterminowane wypożyczenie")
    void daneStartowe() {
        Clock zegar = Clock.fixed(Instant.parse("2026-12-01T10:00:00Z"), ZoneOffset.UTC);

        DaneStartowe.zaladuj(klienci, sprzet, new FabrykaSprzetu(), zegar);

        assertEquals(3, klienci.wszystkie().size());
        assertEquals(7, sprzet.wszystkie().size());
        assertEquals(5, klient("K-1").liczbaZakonczonychWypozyczen());
        Klient piotr = klient("K-2");
        assertEquals(new SprzetId("ROW-2"), piotr.aktywneWypozyczenia().getFirst().sprzetId());
        assertFalse(sprzet.znajdz(new SprzetId("ROW-2")).orElseThrow().czyDostepny());
    }

    private Klient klient(String id) {
        return klienci.znajdz(new KlientId(id)).orElseThrow();
    }
}
