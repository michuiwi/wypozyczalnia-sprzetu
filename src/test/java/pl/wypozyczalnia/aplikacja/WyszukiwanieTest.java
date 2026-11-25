package pl.wypozyczalnia.aplikacja;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.sprzet.SprzetId;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WyszukiwanieTest {

    private final SrodowiskoTestowe srodowisko = new SrodowiskoTestowe();

    @Test
    @DisplayName("Metoda generyczna odnajduje zarówno klientów, jak i sprzęt")
    void wyszukiwanieRoznychEncji() {
        assertEquals(srodowisko.jan(), Wyszukiwanie.wymagaj(srodowisko.klienci, SrodowiskoTestowe.JAN, "klienta"));
        assertEquals(srodowisko.sprzet(SrodowiskoTestowe.ROWER),
                Wyszukiwanie.wymagaj(srodowisko.sprzet, SrodowiskoTestowe.ROWER, "sprzętu"));
    }

    @Test
    @DisplayName("Brak encji kończy się czytelnym wyjątkiem z identyfikatorem")
    void brakEncji() {
        ZasobNieIstnieje blad = assertThrows(ZasobNieIstnieje.class,
                () -> Wyszukiwanie.wymagaj(srodowisko.sprzet, new SprzetId("XYZ-1"), "sprzętu"));

        assertEquals("Nie ma sprzętu o identyfikatorze XYZ-1", blad.getMessage());
        assertThrows(ZasobNieIstnieje.class,
                () -> Wyszukiwanie.wymagaj(srodowisko.klienci, new KlientId("K-9"), "klienta"));
    }
}
