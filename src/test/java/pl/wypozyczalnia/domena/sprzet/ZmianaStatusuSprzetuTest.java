package pl.wypozyczalnia.domena.sprzet;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ZmianaStatusuSprzetuTest {

    private final Sprzet rower = SprzetTest.nowyRower();

    @Test
    @DisplayName("Sprzętu w serwisie nie można wypożyczyć")
    void sprzetuWSerwisieNieMoznaWypozyczyc() {
        rower.wypozycz();
        rower.zwrocUszkodzony();

        assertThrows(NiedozwolonaZmianaStatusu.class, rower::wypozycz);
        assertEquals(StatusSprzetu.W_SERWISIE, rower.status());
    }

    @Test
    @DisplayName("Wypożyczonego sprzętu nie można wypożyczyć drugi raz")
    void wypozyczonegoSprzetuNieMoznaWypozyczycPonownie() {
        rower.wypozycz();

        assertThrows(NiedozwolonaZmianaStatusu.class, rower::wypozycz);
    }

    @Test
    @DisplayName("Nie można zwrócić sprzętu, który nie był wypożyczony")
    void nieMoznaZwrocicNiewypozyczonegoSprzetu() {
        assertThrows(NiedozwolonaZmianaStatusu.class, rower::zwrocSprawny);
        assertThrows(NiedozwolonaZmianaStatusu.class, rower::zwrocUszkodzony);
    }

    @Test
    @DisplayName("Serwis można zakończyć tylko dla sprzętu, który jest w serwisie")
    void nieMoznaZakonczycSerwisuSprzetuSpozaSerwisu() {
        assertThrows(NiedozwolonaZmianaStatusu.class, rower::zakonczSerwis);
    }

    @Test
    @DisplayName("Po zakończeniu serwisu sprzęt znów jest dostępny")
    void zakonczenieSerwisuPrzywracaDostepnosc() {
        rower.wypozycz();
        rower.zwrocUszkodzony();

        rower.zakonczSerwis();

        assertEquals(StatusSprzetu.DOSTEPNY, rower.status());
    }
}
