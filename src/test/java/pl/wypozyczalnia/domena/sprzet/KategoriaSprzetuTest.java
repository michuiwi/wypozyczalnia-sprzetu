package pl.wypozyczalnia.domena.sprzet;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.klient.OkresWypozyczenia;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KategoriaSprzetuTest {

    @Test
    @DisplayName("Żadna kategoria nie pozwala wypożyczyć na dłużej niż ogólny limit")
    void limitKategoriiNiePrzekraczaLimituOgolnego() {
        for (KategoriaSprzetu kategoria : KategoriaSprzetu.values()) {
            assertTrue(kategoria.maksymalnaLiczbaDni() <= OkresWypozyczenia.MAKSYMALNA_LICZBA_DNI,
                    kategoria.name());
        }
    }

    @Test
    @DisplayName("Kajak można wypożyczyć najwyżej na 3 dni")
    void limitDlaKajaka() {
        assertEquals(3, KategoriaSprzetu.KAJAK.maksymalnaLiczbaDni());
    }
}
