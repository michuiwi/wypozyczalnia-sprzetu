package pl.wypozyczalnia.domena.klient;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static pl.wypozyczalnia.domena.klient.KlientTest.ROWER;
import static pl.wypozyczalnia.domena.klient.KlientTest.START;

class KaraZaSpoznienieTest {

    private final Klient klient = KlientTest.nowyKlient();

    @Test
    @DisplayName("Zwrot w terminie nie powoduje kary ani zadłużenia")
    void zwrotWTerminieBezKary() {
        klient.wypozycz(ROWER, OkresWypozyczenia.od(START, 3), Pieniadze.zl(50), Pieniadze.zl(150));

        Wypozyczenie w = klient.zwroc(ROWER, START.plusDays(3));

        assertEquals(Pieniadze.ZERO, w.kara());
        assertEquals(Pieniadze.ZERO, klient.zadluzenie());
    }

    @Test
    @DisplayName("Za każdy dzień spóźnienia naliczane jest 150% stawki dziennej")
    void karaZaDwaDniSpoznienia() {
        klient.wypozycz(ROWER, OkresWypozyczenia.od(START, 3), Pieniadze.zl(50), Pieniadze.zl(150));

        Wypozyczenie w = klient.zwroc(ROWER, START.plusDays(5));

        assertEquals(Pieniadze.zl(150), w.kara());
        assertEquals(Pieniadze.zl(150), klient.zadluzenie());
    }

    @Test
    @DisplayName("Kary z kilku spóźnionych zwrotów sumują się w zadłużeniu klienta")
    void karySieSumuja() {
        SprzetId narty = new SprzetId("NAR-1");
        klient.wypozycz(ROWER, OkresWypozyczenia.od(START, 1), Pieniadze.zl(50), Pieniadze.zl(50));
        klient.wypozycz(narty, OkresWypozyczenia.od(START, 1), Pieniadze.zl(50), Pieniadze.zl(50));

        klient.zwroc(ROWER, START.plusDays(2));
        klient.zwroc(narty, START.plusDays(2));

        assertEquals(Pieniadze.zl(150), klient.zadluzenie());
    }
}
