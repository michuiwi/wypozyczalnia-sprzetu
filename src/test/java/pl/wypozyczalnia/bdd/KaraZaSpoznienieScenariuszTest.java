package pl.wypozyczalnia.bdd;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.aplikacja.PodsumowanieZwrotu;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.klient.KlientZablokowany;
import pl.wypozyczalnia.domena.sprzet.KategoriaSprzetu;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pl.wypozyczalnia.bdd.WypozyczalniaTestowa.DZIS;

/**
 * Scenariusz: Kara za spóźniony zwrot.
 * Zakładając, że klient wypożyczył rower ze stawką 50 zł na 3 dni,
 * gdy zwraca go 2 dni po terminie,
 * wtedy zostaje naliczona kara 150 zł (2 × 150% stawki), a klient nie może wypożyczać do czasu spłaty.
 */
class KaraZaSpoznienieScenariuszTest {

    private final WypozyczalniaTestowa wypozyczalnia = new WypozyczalniaTestowa();

    @Test
    @DisplayName("Zakładając, że klient wypożyczył rower za 50 zł/dzień na 3 dni, gdy zwraca go 2 dni po terminie, "
            + "wtedy naliczona zostaje kara 150 zł i klient zostaje zablokowany")
    void spoznionyZwrotNaliczaKareIBlokujeKlienta() {
        // given
        KlientId klient = wypozyczalnia.rejestracja.zarejestruj("Ola Nowak", "ola@poczta.pl").id();
        SprzetId rower = wypozyczalnia.dodawanieSprzetu.dodaj(KategoriaSprzetu.ROWER, "Rower", Pieniadze.zl(50)).id();
        wypozyczalnia.wypozyczenie.wypozycz(klient, rower, DZIS, 3);
        WypozyczalniaTestowa poTerminie = wypozyczalnia.przesunCzasO(5);

        // when
        PodsumowanieZwrotu podsumowanie = poTerminie.zwrot.zwroc(rower, poTerminie.dzis(), false);

        // then
        assertEquals(Pieniadze.zl(150), podsumowanie.kara());
        assertEquals(Pieniadze.zl(150), podsumowanie.zadluzenieKlienta());
        SprzetId narty = poTerminie.dodawanieSprzetu.dodaj(KategoriaSprzetu.NARTY, "Narty").id();
        assertThrows(KlientZablokowany.class,
                () -> poTerminie.wypozyczenie.wypozycz(klient, narty, poTerminie.dzis(), 1));
        assertTrue(poTerminie.klient(klient).czyZablokowany());
    }
}
