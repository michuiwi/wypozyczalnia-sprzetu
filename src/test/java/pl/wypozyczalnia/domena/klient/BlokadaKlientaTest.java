package pl.wypozyczalnia.domena.klient;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pl.wypozyczalnia.domena.klient.KlientTest.ROWER;
import static pl.wypozyczalnia.domena.klient.KlientTest.START;

class BlokadaKlientaTest {

    private final Klient klient = KlientTest.nowyKlient();
    private final OkresWypozyczenia okres = OkresWypozyczenia.od(START, 1);

    @Test
    @DisplayName("Klient bez zadłużenia nie jest zablokowany")
    void klientBezZadluzenia() {
        assertFalse(klient.czyZablokowany());
    }

    @Test
    @DisplayName("Klient z nieopłaconą karą nie może wypożyczyć sprzętu")
    void klientZKaraJestZablokowany() {
        klient.wypozycz(ROWER, okres, Pieniadze.zl(50), Pieniadze.zl(50));
        klient.zwroc(ROWER, START.plusDays(3));

        assertTrue(klient.czyZablokowany());
        assertThrows(KlientZablokowany.class,
                () -> klient.wypozycz(new SprzetId("NAR-1"), okres, Pieniadze.zl(60), Pieniadze.zl(60)));
        assertEquals(0, klient.aktywneWypozyczenia().size());
    }
}
