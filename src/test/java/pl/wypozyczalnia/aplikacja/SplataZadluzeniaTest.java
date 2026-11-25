package pl.wypozyczalnia.aplikacja;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.domena.klient.OkresWypozyczenia;
import pl.wypozyczalnia.domena.wspolne.NieprawidlowaKwota;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static pl.wypozyczalnia.aplikacja.SrodowiskoTestowe.DZIS;
import static pl.wypozyczalnia.aplikacja.SrodowiskoTestowe.JAN;
import static pl.wypozyczalnia.aplikacja.SrodowiskoTestowe.ROWER;

class SplataZadluzeniaTest {

    private final SrodowiskoTestowe srodowisko = new SrodowiskoTestowe();
    private final SplataZadluzenia splata = new SplataZadluzenia(srodowisko.klienci);

    @BeforeEach
    void janMaKare75zl() {
        Klient jan = srodowisko.jan();
        jan.wypozycz(ROWER, OkresWypozyczenia.od(DZIS.minusDays(2), 1), Pieniadze.zl(50), Pieniadze.zl(50));
        jan.zwroc(ROWER, DZIS);
    }

    @Test
    @DisplayName("Spłata całej kary odblokowuje klienta")
    void pelnaSplata() {
        assertEquals(Pieniadze.ZERO, splata.splac(JAN, Pieniadze.zl(75)));
        assertFalse(srodowisko.jan().czyZablokowany());
    }

    @Test
    @DisplayName("Wpłata wyższa niż zadłużenie jest odrzucana")
    void zbytWysokaWplata() {
        assertThrows(NieprawidlowaKwota.class, () -> splata.splac(JAN, Pieniadze.zl(100)));
        assertEquals(Pieniadze.zl(75), srodowisko.jan().zadluzenie());
    }
}
