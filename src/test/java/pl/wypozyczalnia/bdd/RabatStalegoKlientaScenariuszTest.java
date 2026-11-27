package pl.wypozyczalnia.bdd;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.aplikacja.PotwierdzenieWypozyczenia;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.sprzet.KategoriaSprzetu;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static pl.wypozyczalnia.bdd.WypozyczalniaTestowa.DZIS;

/**
 * Scenariusz: Rabat dla stałego klienta.
 * Zakładając, że klientka ma 5 zakończonych wypożyczeń,
 * gdy wypożycza narty za 60 zł/dzień na 2 dni,
 * wtedy płaci 108 zł zamiast 120 zł dzięki rabatowi 10%.
 */
class RabatStalegoKlientaScenariuszTest {

    private final WypozyczalniaTestowa wypozyczalnia = new WypozyczalniaTestowa();

    @Test
    @DisplayName("Zakładając, że klientka ma 5 zakończonych wypożyczeń, gdy wypożycza narty za 60 zł/dzień na 2 dni, "
            + "wtedy płaci 108 zł z rabatem stałego klienta")
    void stalaKlientkaDostajeRabat() {
        // given
        KlientId anna = wypozyczalnia.rejestracja.zarejestruj("Anna Nowak", "anna@poczta.pl").id();
        SprzetId narty = wypozyczalnia.dodawanieSprzetu.dodaj(KategoriaSprzetu.NARTY, "Narty").id();
        for (int i = 0; i < 5; i++) {
            wypozyczalnia.wypozyczenie.wypozycz(anna, narty, DZIS, 1);
            wypozyczalnia.zwrot.zwroc(narty, DZIS, false);
        }

        // when
        PotwierdzenieWypozyczenia potwierdzenie = wypozyczalnia.wypozyczenie.wypozycz(anna, narty, DZIS, 2);

        // then
        assertEquals(Pieniadze.zl(108), potwierdzenie.wycena().kwota());
        assertEquals("rabat stałego klienta 10%", potwierdzenie.wycena().zastosowanaPolityka());
    }
}
