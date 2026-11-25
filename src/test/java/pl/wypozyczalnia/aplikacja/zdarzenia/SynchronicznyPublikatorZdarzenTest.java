package pl.wypozyczalnia.aplikacja.zdarzenia;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.zdarzenia.SerwisZakonczony;
import pl.wypozyczalnia.domena.zdarzenia.SprzetZwrocony;
import pl.wypozyczalnia.domena.zdarzenia.ZdarzenieDomenowe;
import pl.wypozyczalnia.domena.klient.KlientId;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SynchronicznyPublikatorZdarzenTest {

    private final SynchronicznyPublikatorZdarzen publikator = new SynchronicznyPublikatorZdarzen();
    private final SerwisZakonczony serwis = new SerwisZakonczony(new SprzetId("ROW-1"));
    private final SprzetZwrocony zwrot = new SprzetZwrocony(new KlientId("K-1"), new SprzetId("ROW-1"), false);

    @Test
    @DisplayName("Słuchacz konkretnego typu dostaje tylko zdarzenia tego typu")
    void sluchaczKonkretnegoTypu() {
        List<SerwisZakonczony> odebrane = new ArrayList<>();
        publikator.subskrybuj(SerwisZakonczony.class, odebrane::add);

        publikator.publikuj(zwrot);
        publikator.publikuj(serwis);

        assertEquals(List.of(serwis), odebrane);
    }

    @Test
    @DisplayName("Słuchacz wszystkich zdarzeń dostaje każde zdarzenie w kolejności publikacji")
    void sluchaczWszystkichZdarzen() {
        List<ZdarzenieDomenowe> odebrane = new ArrayList<>();
        publikator.subskrybuj(ZdarzenieDomenowe.class, odebrane::add);

        publikator.publikuj(zwrot);
        publikator.publikuj(serwis);

        assertEquals(List.of(zwrot, serwis), odebrane);
    }
}
