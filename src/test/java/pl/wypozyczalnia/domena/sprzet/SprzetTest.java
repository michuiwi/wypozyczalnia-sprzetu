package pl.wypozyczalnia.domena.sprzet;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.wspolne.NieprawidloweDane;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SprzetTest {

    static Sprzet nowyRower() {
        return new Sprzet(new SprzetId("ROW-1"), "Rower górski", KategoriaSprzetu.ROWER, Pieniadze.zl(50));
    }

    @Test
    @DisplayName("Nowy sprzęt jest dostępny do wypożyczenia")
    void nowySprzetJestDostepny() {
        assertTrue(nowyRower().czyDostepny());
    }

    @Test
    @DisplayName("Sprzęt bez nazwy lub z zerową stawką jest odrzucany")
    void niepoprawneDaneSprzetu() {
        SprzetId id = new SprzetId("ROW-1");
        assertThrows(NieprawidloweDane.class,
                () -> new Sprzet(id, " ", KategoriaSprzetu.ROWER, Pieniadze.zl(50)));
        assertThrows(NieprawidloweDane.class,
                () -> new Sprzet(id, "Rower", KategoriaSprzetu.ROWER, Pieniadze.ZERO));
    }

    @Test
    @DisplayName("Wypożyczony i zwrócony sprawny sprzęt wraca do puli dostępnych")
    void wypozyczenieIZwrotSprawnego() {
        Sprzet rower = nowyRower();

        rower.wypozycz();
        assertEquals(StatusSprzetu.WYPOZYCZONY, rower.status());

        rower.zwrocSprawny();
        assertEquals(StatusSprzetu.DOSTEPNY, rower.status());
    }

    @Test
    @DisplayName("Zwrócony uszkodzony sprzęt trafia do serwisu")
    void zwrotUszkodzonegoKierujeDoSerwisu() {
        Sprzet rower = nowyRower();
        rower.wypozycz();

        rower.zwrocUszkodzony();

        assertEquals(StatusSprzetu.W_SERWISIE, rower.status());
    }
}
