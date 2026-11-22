package pl.wypozyczalnia.domena.klient;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.wspolne.NieprawidlowaKwota;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pl.wypozyczalnia.domena.klient.KlientTest.ROWER;
import static pl.wypozyczalnia.domena.klient.KlientTest.START;

class SplataZadluzeniaTest {

    private final Klient klient = KlientTest.nowyKlient();

    @BeforeEach
    void klientZKaraZa2Dni() {
        klient.wypozycz(ROWER, OkresWypozyczenia.od(START, 1), Pieniadze.zl(50), Pieniadze.zl(50));
        klient.zwroc(ROWER, START.plusDays(3));
    }

    @Test
    @DisplayName("Spłata całego zadłużenia zdejmuje blokadę klienta")
    void splataCalosciZdejmujeBlokade() {
        klient.splac(Pieniadze.zl(150));

        assertEquals(Pieniadze.ZERO, klient.zadluzenie());
        assertFalse(klient.czyZablokowany());
    }

    @Test
    @DisplayName("Częściowa spłata zmniejsza zadłużenie, ale blokada pozostaje")
    void czesciowaSplataNieZdejmujeBlokady() {
        klient.splac(Pieniadze.zl(100));

        assertEquals(Pieniadze.zl(50), klient.zadluzenie());
        assertTrue(klient.czyZablokowany());
    }

    @Test
    @DisplayName("Wpłata większa niż zadłużenie lub zerowa jest odrzucana")
    void niepoprawnaWplata() {
        assertThrows(NieprawidlowaKwota.class, () -> klient.splac(Pieniadze.zl(151)));
        assertThrows(NieprawidlowaKwota.class, () -> klient.splac(Pieniadze.ZERO));
        assertEquals(Pieniadze.zl(150), klient.zadluzenie());
    }
}
