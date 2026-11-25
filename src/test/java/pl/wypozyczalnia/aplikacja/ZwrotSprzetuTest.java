package pl.wypozyczalnia.aplikacja;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.aplikacja.reguly.RegulyWniosku;
import pl.wypozyczalnia.domena.cennik.KalkulatorOplat;
import pl.wypozyczalnia.domena.klient.BrakAktywnegoWypozyczenia;
import pl.wypozyczalnia.domena.klient.OkresWypozyczenia;
import pl.wypozyczalnia.domena.sprzet.StatusSprzetu;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;
import pl.wypozyczalnia.domena.zdarzenia.NaliczonoKare;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pl.wypozyczalnia.aplikacja.SrodowiskoTestowe.DZIS;
import static pl.wypozyczalnia.aplikacja.SrodowiskoTestowe.JAN;
import static pl.wypozyczalnia.aplikacja.SrodowiskoTestowe.ROWER;

class ZwrotSprzetuTest {

    private final SrodowiskoTestowe srodowisko = new SrodowiskoTestowe();
    private final ZwrotSprzetu zwrot = new ZwrotSprzetu(srodowisko.klienci, srodowisko.sprzet, srodowisko.zegar,
            srodowisko.publikator);

    private void wypozyczonoRowerNa3Dni(int dniTemu) {
        srodowisko.jan().wypozycz(ROWER, OkresWypozyczenia.od(DZIS.minusDays(dniTemu), 3),
                Pieniadze.zl(50), Pieniadze.zl(150));
        srodowisko.sprzet(ROWER).wypozycz();
    }

    @Test
    @DisplayName("Zwrot sprawnego sprzętu w terminie przywraca jego dostępność bez kary")
    void zwrotWTerminie() {
        wypozyczonoRowerNa3Dni(3);

        PodsumowanieZwrotu podsumowanie = zwrot.zwroc(ROWER, DZIS, false);

        assertEquals(Pieniadze.ZERO, podsumowanie.kara());
        assertEquals(StatusSprzetu.DOSTEPNY, podsumowanie.statusSprzetu());
        assertTrue(srodowisko.jan().aktywneWypozyczenia().isEmpty());
        assertTrue(srodowisko.zdarzenia.stream().noneMatch(NaliczonoKare.class::isInstance));
    }

    @Test
    @DisplayName("Spóźniony zwrot nalicza karę i blokuje klienta")
    void spoznionyZwrot() {
        wypozyczonoRowerNa3Dni(5);

        PodsumowanieZwrotu podsumowanie = zwrot.zwroc(ROWER, DZIS, false);

        assertEquals(Pieniadze.zl(150), podsumowanie.kara());
        assertTrue(srodowisko.jan().czyZablokowany());
        assertTrue(srodowisko.zdarzenia.stream().anyMatch(NaliczonoKare.class::isInstance));
    }

    @Test
    @DisplayName("Uszkodzony sprzęt po zwrocie trafia do serwisu")
    void zwrotUszkodzonego() {
        wypozyczonoRowerNa3Dni(3);

        zwrot.zwroc(ROWER, DZIS, true);

        assertEquals(StatusSprzetu.W_SERWISIE, srodowisko.sprzet(ROWER).status());
    }

    @Test
    @DisplayName("Nie można zwrócić sprzętu, który nie jest wypożyczony, ani podać przyszłej daty")
    void niepoprawnyZwrot() {
        assertThrows(BrakAktywnegoWypozyczenia.class, () -> zwrot.zwroc(ROWER, DZIS, false));
        wypozyczonoRowerNa3Dni(3);
        assertThrows(NaruszonaRegulaWypozyczenia.class, () -> zwrot.zwroc(ROWER, DZIS.plusDays(1), false));
    }

    @Test
    @DisplayName("Sprzęt zwrócony przez przypadek użycia można wypożyczyć ponownie")
    void ponowneWypozyczeniePoZwrocie() {
        wypozyczonoRowerNa3Dni(3);
        zwrot.zwroc(ROWER, DZIS, false);
        WypozyczenieSprzetu wypozyczenie = new WypozyczenieSprzetu(srodowisko.klienci, srodowisko.sprzet,
                KalkulatorOplat.zDomyslnymiPolitykami(), RegulyWniosku.standardowe(srodowisko.zegar), srodowisko.publikator);

        wypozyczenie.wypozycz(JAN, ROWER, DZIS, 1);

        assertEquals(StatusSprzetu.WYPOZYCZONY, srodowisko.sprzet(ROWER).status());
    }
}
