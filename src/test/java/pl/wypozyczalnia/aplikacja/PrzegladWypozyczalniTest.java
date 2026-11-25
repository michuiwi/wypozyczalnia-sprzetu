package pl.wypozyczalnia.aplikacja;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.klient.KlientId;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PrzegladWypozyczalniTest {

    private final SrodowiskoTestowe srodowisko = new SrodowiskoTestowe();
    private final PrzegladWypozyczalni przeglad = new PrzegladWypozyczalni(srodowisko.klienci, srodowisko.sprzet);

    @Test
    @DisplayName("Przegląd pokazuje cały sprzęt i osobno tylko dostępny")
    void listySprzetu() {
        srodowisko.sprzet(SrodowiskoTestowe.ROWER).wypozycz();

        assertEquals(2, przeglad.calySprzet().size());
        assertEquals(1, przeglad.dostepnySprzet().size());
    }

    @Test
    @DisplayName("Szczegóły nieistniejącego klienta kończą się czytelnym błędem")
    void nieistniejacyKlient() {
        assertEquals(srodowisko.jan(), przeglad.klient(SrodowiskoTestowe.JAN));
        assertThrows(ZasobNieIstnieje.class, () -> przeglad.klient(new KlientId("K-7")));
    }
}
