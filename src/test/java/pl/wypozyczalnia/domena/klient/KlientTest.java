package pl.wypozyczalnia.domena.klient;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.wspolne.NieprawidloweDane;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KlientTest {

    static final LocalDate START = LocalDate.of(2026, 12, 1);
    static final SprzetId ROWER = new SprzetId("ROW-1");

    static Klient nowyKlient() {
        return new Klient(new KlientId("K-1"), "Jan Kowalski", new Email("jan@poczta.pl"));
    }

    private final Klient klient = nowyKlient();

    @Test
    @DisplayName("Klient bez imienia i nazwiska jest odrzucany")
    void klientBezImieniaINazwiska() {
        assertThrows(NieprawidloweDane.class,
                () -> new Klient(new KlientId("K-2"), " ", new Email("a@b.pl")));
    }

    @Test
    @DisplayName("Wypożyczenie pojawia się na liście aktywnych wypożyczeń klienta")
    void wypozyczenieJestAktywne() {
        Wypozyczenie w = klient.wypozycz(ROWER, OkresWypozyczenia.od(START, 2), Pieniadze.zl(50), Pieniadze.zl(100));

        assertEquals(List.of(w), klient.aktywneWypozyczenia());
        assertEquals(new WypozyczenieId("K-1/1"), w.id());
    }

    @Test
    @DisplayName("Zwrot kończy wypożyczenie danego sprzętu")
    void zwrotKonczyWypozyczenie() {
        klient.wypozycz(ROWER, OkresWypozyczenia.od(START, 2), Pieniadze.zl(50), Pieniadze.zl(100));

        klient.zwroc(ROWER, START.plusDays(2));

        assertTrue(klient.aktywneWypozyczenia().isEmpty());
        assertEquals(1, klient.liczbaZakonczonychWypozyczen());
    }

    @Test
    @DisplayName("Nie można zwrócić sprzętu, którego klient nie wypożyczył")
    void zwrotNiewypozyczonegoSprzetu() {
        assertThrows(BrakAktywnegoWypozyczenia.class, () -> klient.zwroc(ROWER, START));
    }

    @Test
    @DisplayName("Lista wypożyczeń zwracana na zewnątrz jest niemodyfikowalna")
    void listaWypozyczenJestKopiaObronna() {
        klient.wypozycz(ROWER, OkresWypozyczenia.od(START, 2), Pieniadze.zl(50), Pieniadze.zl(100));

        assertThrows(UnsupportedOperationException.class, () -> klient.wypozyczenia().clear());
        assertThrows(UnsupportedOperationException.class, () -> klient.aktywneWypozyczenia().clear());
        assertEquals(1, klient.wypozyczenia().size());
    }
}
