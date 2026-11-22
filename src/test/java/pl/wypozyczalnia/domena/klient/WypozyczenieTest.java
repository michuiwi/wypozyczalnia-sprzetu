package pl.wypozyczalnia.domena.klient;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WypozyczenieTest {

    private static final LocalDate START = LocalDate.of(2026, 12, 1);

    private final Wypozyczenie wypozyczenie = new Wypozyczenie(new WypozyczenieId("K-1/1"),
            new SprzetId("ROW-1"), OkresWypozyczenia.od(START, 3), Pieniadze.zl(50), Pieniadze.zl(150));

    @Test
    @DisplayName("Nowe wypożyczenie jest aktywne i nie ma daty zwrotu")
    void noweWypozyczenieJestAktywne() {
        assertTrue(wypozyczenie.czyAktywne());
        assertEquals(Optional.empty(), wypozyczenie.dataZwrotu());
    }

    @Test
    @DisplayName("Zakończenie zapisuje datę zwrotu")
    void zakonczenieZapisujeDateZwrotu() {
        wypozyczenie.zakoncz(START.plusDays(3));

        assertFalse(wypozyczenie.czyAktywne());
        assertEquals(Optional.of(START.plusDays(3)), wypozyczenie.dataZwrotu());
    }

    @Test
    @DisplayName("Data zwrotu nie może poprzedzać początku wypożyczenia")
    void zwrotPrzedPoczatkiemJestOdrzucany() {
        assertThrows(NieprawidlowyOkres.class, () -> wypozyczenie.zakoncz(START.minusDays(1)));
        assertTrue(wypozyczenie.czyAktywne());
    }
}
