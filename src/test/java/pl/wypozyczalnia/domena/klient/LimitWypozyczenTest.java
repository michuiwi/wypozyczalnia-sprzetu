package pl.wypozyczalnia.domena.klient;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static pl.wypozyczalnia.domena.klient.KlientTest.START;

class LimitWypozyczenTest {

    private final Klient klient = KlientTest.nowyKlient();
    private final OkresWypozyczenia okres = OkresWypozyczenia.od(START, 2);

    private void wypozycz(String sprzet) {
        klient.wypozycz(new SprzetId(sprzet), okres, Pieniadze.zl(50), Pieniadze.zl(100));
    }

    @Test
    @DisplayName("Klient może mieć jednocześnie 3 aktywne wypożyczenia")
    void trzyAktywneWypozyczeniaSaDozwolone() {
        wypozycz("ROW-1");
        wypozycz("ROW-2");
        wypozycz("NAR-1");

        assertEquals(3, klient.aktywneWypozyczenia().size());
    }

    @Test
    @DisplayName("Klient z 3 aktywnymi wypożyczeniami nie może wypożyczyć czwartego sprzętu")
    void czwarteWypozyczenieJestBlokowane() {
        wypozycz("ROW-1");
        wypozycz("ROW-2");
        wypozycz("NAR-1");

        assertThrows(PrzekroczonyLimitWypozyczen.class, () -> wypozycz("KAJ-1"));
        assertEquals(3, klient.aktywneWypozyczenia().size());
    }

    @Test
    @DisplayName("Po zwrocie sprzętu klient znów może wypożyczyć kolejny")
    void zwrotZwalniaMiejsceWLimicie() {
        wypozycz("ROW-1");
        wypozycz("ROW-2");
        wypozycz("NAR-1");
        klient.zwroc(new SprzetId("ROW-1"), START.plusDays(2));

        wypozycz("KAJ-1");

        assertEquals(3, klient.aktywneWypozyczenia().size());
    }
}
