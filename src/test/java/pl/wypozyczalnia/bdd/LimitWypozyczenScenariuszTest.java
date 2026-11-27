package pl.wypozyczalnia.bdd;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.klient.PrzekroczonyLimitWypozyczen;
import pl.wypozyczalnia.domena.sprzet.KategoriaSprzetu;
import pl.wypozyczalnia.domena.sprzet.SprzetId;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pl.wypozyczalnia.bdd.WypozyczalniaTestowa.DZIS;

/**
 * Scenariusz: Limit aktywnych wypożyczeń.
 * Zakładając, że klient ma 3 aktywne wypożyczenia,
 * gdy próbuje wypożyczyć czwarty sprzęt,
 * wtedy wypożyczenie zostaje odrzucone, a sprzęt pozostaje dostępny.
 */
class LimitWypozyczenScenariuszTest {

    private final WypozyczalniaTestowa wypozyczalnia = new WypozyczalniaTestowa();

    @Test
    @DisplayName("Zakładając, że klient ma 3 aktywne wypożyczenia, gdy próbuje wypożyczyć czwarty sprzęt, "
            + "wtedy wypożyczenie zostaje odrzucone, a sprzęt pozostaje dostępny")
    void klientZTrzemaAktywnymiWypozyczeniamiNieMozeWypozyczycCzwartegoSprzetu() {
        // given
        KlientId klient = wypozyczalnia.rejestracja.zarejestruj("Jan Kowalski", "jan@poczta.pl").id();
        for (int i = 1; i <= 3; i++) {
            SprzetId rower = wypozyczalnia.dodawanieSprzetu.dodaj(KategoriaSprzetu.ROWER, "Rower " + i).id();
            wypozyczalnia.wypozyczenie.wypozycz(klient, rower, DZIS, 2);
        }
        SprzetId narty = wypozyczalnia.dodawanieSprzetu.dodaj(KategoriaSprzetu.NARTY, "Narty").id();

        // when
        PrzekroczonyLimitWypozyczen odmowa = assertThrows(PrzekroczonyLimitWypozyczen.class,
                () -> wypozyczalnia.wypozyczenie.wypozycz(klient, narty, DZIS, 2));

        // then
        assertTrue(odmowa.getMessage().contains("3 aktywne wypożyczenia"));
        assertTrue(wypozyczalnia.sprzet(narty).czyDostepny());
        assertEquals(3, wypozyczalnia.klient(klient).aktywneWypozyczenia().size());
    }
}
