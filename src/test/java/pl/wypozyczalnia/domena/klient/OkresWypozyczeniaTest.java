package pl.wypozyczalnia.domena.klient;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OkresWypozyczeniaTest {

    private static final LocalDate DZIS = LocalDate.of(2026, 12, 1);

    @Test
    @DisplayName("Okres od 1 do 14 dni jest poprawny")
    void poprawnyOkres() {
        assertEquals(1, OkresWypozyczenia.od(DZIS, 1).liczbaDni());
        assertEquals(14, OkresWypozyczenia.od(DZIS, 14).liczbaDni());
    }

    @Test
    @DisplayName("Okres krótszy niż 1 dzień jest odrzucany")
    void zbytKrotkiOkres() {
        assertThrows(NieprawidlowyOkres.class, () -> OkresWypozyczenia.od(DZIS, 0));
        assertThrows(NieprawidlowyOkres.class, () -> new OkresWypozyczenia(DZIS, DZIS.minusDays(3)));
    }

    @Test
    @DisplayName("Okres dłuższy niż 14 dni jest odrzucany")
    void zbytDlugiOkres() {
        assertThrows(NieprawidlowyOkres.class, () -> OkresWypozyczenia.od(DZIS, 15));
    }

    @Test
    @DisplayName("Zwrot w terminie oznacza zero dni spóźnienia")
    void zwrotWTerminie() {
        OkresWypozyczenia okres = OkresWypozyczenia.od(DZIS, 3);
        assertEquals(0, okres.dniSpoznienia(DZIS.plusDays(3)));
        assertEquals(0, okres.dniSpoznienia(DZIS.plusDays(1)));
    }

    @Test
    @DisplayName("Każdy dzień po planowanym zwrocie to dzień spóźnienia")
    void zwrotPoTerminie() {
        assertEquals(2, OkresWypozyczenia.od(DZIS, 3).dniSpoznienia(DZIS.plusDays(5)));
    }
}
