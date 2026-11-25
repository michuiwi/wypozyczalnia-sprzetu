package pl.wypozyczalnia.aplikacja;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.sprzet.NiedozwolonaZmianaStatusu;
import pl.wypozyczalnia.domena.sprzet.Sprzet;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.sprzet.StatusSprzetu;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static pl.wypozyczalnia.aplikacja.SrodowiskoTestowe.ROWER;

class ObslugaSerwisuTest {

    private final SrodowiskoTestowe srodowisko = new SrodowiskoTestowe();
    private final ObslugaSerwisu serwis = new ObslugaSerwisu(srodowisko.sprzet, srodowisko.publikator);

    @Test
    @DisplayName("Po zakończeniu serwisu sprzęt wraca do puli dostępnych")
    void zakonczenieSerwisu() {
        Sprzet rower = srodowisko.sprzet(ROWER);
        rower.wypozycz();
        rower.zwrocUszkodzony();

        serwis.zakonczSerwis(ROWER);

        assertEquals(StatusSprzetu.DOSTEPNY, srodowisko.sprzet(ROWER).status());
    }

    @Test
    @DisplayName("Nie można zakończyć serwisu sprzętu, który w nim nie jest")
    void sprzetPozaSerwisem() {
        assertThrows(NiedozwolonaZmianaStatusu.class, () -> serwis.zakonczSerwis(ROWER));
    }

    @Test
    @DisplayName("Nieistniejący sprzęt powoduje czytelny błąd")
    void nieistniejacySprzet() {
        assertThrows(ZasobNieIstnieje.class, () -> serwis.zakonczSerwis(new SprzetId("XYZ-9")));
    }
}
