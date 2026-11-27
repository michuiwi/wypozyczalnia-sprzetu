package pl.wypozyczalnia.bdd;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.sprzet.KategoriaSprzetu;
import pl.wypozyczalnia.domena.sprzet.NiedozwolonaZmianaStatusu;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.sprzet.StatusSprzetu;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pl.wypozyczalnia.bdd.WypozyczalniaTestowa.DZIS;

/**
 * Scenariusz: Sprzęt w serwisie.
 * Zakładając, że kajak został zwrócony jako uszkodzony i trafił do serwisu,
 * gdy inny klient próbuje go wypożyczyć,
 * wtedy wypożyczenie zostaje odrzucone, a kajak nadal jest w serwisie.
 */
class SprzetWSerwisieScenariuszTest {

    private final WypozyczalniaTestowa wypozyczalnia = new WypozyczalniaTestowa();

    @Test
    @DisplayName("Zakładając, że kajak zwrócono jako uszkodzony, gdy inny klient próbuje go wypożyczyć, "
            + "wtedy wypożyczenie zostaje odrzucone, a kajak pozostaje w serwisie")
    void sprzetuWSerwisieNieMoznaWypozyczyc() {
        // given
        KlientId pierwszy = wypozyczalnia.rejestracja.zarejestruj("Jan Kowalski", "jan@poczta.pl").id();
        KlientId drugi = wypozyczalnia.rejestracja.zarejestruj("Ola Nowak", "ola@poczta.pl").id();
        SprzetId kajak = wypozyczalnia.dodawanieSprzetu.dodaj(KategoriaSprzetu.KAJAK, "Kajak").id();
        wypozyczalnia.wypozyczenie.wypozycz(pierwszy, kajak, DZIS, 1);
        wypozyczalnia.zwrot.zwroc(kajak, DZIS, true);

        // when
        NiedozwolonaZmianaStatusu odmowa = assertThrows(NiedozwolonaZmianaStatusu.class,
                () -> wypozyczalnia.wypozyczenie.wypozycz(drugi, kajak, DZIS, 1));

        // then
        assertTrue(odmowa.getMessage().contains("w serwisie"));
        assertEquals(StatusSprzetu.W_SERWISIE, wypozyczalnia.sprzet(kajak).status());
        assertTrue(wypozyczalnia.klient(drugi).aktywneWypozyczenia().isEmpty());
    }

    @Test
    @DisplayName("Zakładając, że kajak jest w serwisie, gdy serwis zostanie zakończony, "
            + "wtedy kajak można znów wypożyczyć")
    void poSerwisieSprzetMoznaWypozyczyc() {
        // given
        KlientId klient = wypozyczalnia.rejestracja.zarejestruj("Jan Kowalski", "jan@poczta.pl").id();
        SprzetId kajak = wypozyczalnia.dodawanieSprzetu.dodaj(KategoriaSprzetu.KAJAK, "Kajak").id();
        wypozyczalnia.wypozyczenie.wypozycz(klient, kajak, DZIS, 1);
        wypozyczalnia.zwrot.zwroc(kajak, DZIS, true);

        // when
        wypozyczalnia.serwis.zakonczSerwis(kajak);
        wypozyczalnia.wypozyczenie.wypozycz(klient, kajak, DZIS, 1);

        // then
        assertEquals(StatusSprzetu.WYPOZYCZONY, wypozyczalnia.sprzet(kajak).status());
    }
}
