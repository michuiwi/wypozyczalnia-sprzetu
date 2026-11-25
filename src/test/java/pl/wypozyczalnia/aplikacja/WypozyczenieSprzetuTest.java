package pl.wypozyczalnia.aplikacja;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.aplikacja.reguly.RegulyWniosku;
import pl.wypozyczalnia.domena.cennik.KalkulatorOplat;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.sprzet.NiedozwolonaZmianaStatusu;
import pl.wypozyczalnia.domena.sprzet.StatusSprzetu;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;
import pl.wypozyczalnia.domena.zdarzenia.SprzetWypozyczony;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pl.wypozyczalnia.aplikacja.SrodowiskoTestowe.DZIS;
import static pl.wypozyczalnia.aplikacja.SrodowiskoTestowe.JAN;
import static pl.wypozyczalnia.aplikacja.SrodowiskoTestowe.ROWER;

class WypozyczenieSprzetuTest {

    private final SrodowiskoTestowe srodowisko = new SrodowiskoTestowe();
    private final WypozyczenieSprzetu wypozyczenie = new WypozyczenieSprzetu(srodowisko.klienci,
            srodowisko.sprzet, KalkulatorOplat.zDomyslnymiPolitykami(), RegulyWniosku.standardowe(srodowisko.zegar), srodowisko.publikator);

    @Test
    @DisplayName("Poprawne wypożyczenie zmienia status sprzętu i nalicza opłatę")
    void poprawneWypozyczenie() {
        PotwierdzenieWypozyczenia potwierdzenie = wypozyczenie.wypozycz(JAN, ROWER, DZIS, 3);

        assertEquals(Pieniadze.zl(150), potwierdzenie.wycena().kwota());
        assertEquals(StatusSprzetu.WYPOZYCZONY, srodowisko.sprzet(ROWER).status());
        assertEquals(1, srodowisko.jan().aktywneWypozyczenia().size());
        assertEquals(List.of(new SprzetWypozyczony(JAN, ROWER, potwierdzenie.okres(), Pieniadze.zl(150))),
                srodowisko.zdarzenia);
    }

    @Test
    @DisplayName("Wypożyczenie nie może zaczynać się w przeszłości")
    void poczatekWPrzeszlosci() {
        assertThrows(NaruszonaRegulaWypozyczenia.class,
                () -> wypozyczenie.wypozycz(JAN, ROWER, DZIS.minusDays(1), 3));
    }

    @Test
    @DisplayName("Wypożyczenie można zaplanować najwyżej 30 dni naprzód")
    void zbytOdleglyTermin() {
        wypozyczenie.wypozycz(JAN, ROWER, DZIS.plusDays(30), 1);

        assertThrows(NaruszonaRegulaWypozyczenia.class,
                () -> wypozyczenie.wypozycz(JAN, SrodowiskoTestowe.KAJAK, DZIS.plusDays(31), 1));
    }

    @Test
    @DisplayName("Odmowa z powodu niedostępnego sprzętu nie zmienia stanu klienta")
    void niedostepnySprzet() {
        wypozyczenie.wypozycz(JAN, ROWER, DZIS, 3);

        assertThrows(NiedozwolonaZmianaStatusu.class, () -> wypozyczenie.wypozycz(JAN, ROWER, DZIS, 3));
        assertEquals(1, srodowisko.jan().aktywneWypozyczenia().size());
    }

    @Test
    @DisplayName("Nieistniejący klient powoduje czytelny błąd, a sprzęt pozostaje dostępny")
    void nieistniejacyKlient() {
        assertThrows(ZasobNieIstnieje.class,
                () -> wypozyczenie.wypozycz(new KlientId("K-99"), ROWER, DZIS, 3));
        assertTrue(srodowisko.sprzet(ROWER).czyDostepny());
    }

    @Test
    @DisplayName("Kajak można wypożyczyć najwyżej na 3 dni")
    void limitDniDlaKategorii() {
        wypozyczenie.wypozycz(JAN, SrodowiskoTestowe.KAJAK, DZIS, 3);
        srodowisko.sprzet(SrodowiskoTestowe.KAJAK).zwrocSprawny();

        assertThrows(NaruszonaRegulaWypozyczenia.class,
                () -> wypozyczenie.wypozycz(JAN, SrodowiskoTestowe.KAJAK, DZIS, 4));
    }
}
