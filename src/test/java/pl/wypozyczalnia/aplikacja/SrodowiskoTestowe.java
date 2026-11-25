package pl.wypozyczalnia.aplikacja;

import pl.wypozyczalnia.aplikacja.zdarzenia.PublikatorZdarzen;
import pl.wypozyczalnia.domena.klient.Email;
import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.sprzet.KategoriaSprzetu;
import pl.wypozyczalnia.domena.sprzet.Sprzet;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;
import pl.wypozyczalnia.domena.zdarzenia.ZdarzenieDomenowe;
import pl.wypozyczalnia.infrastruktura.RepozytoriumKlientowWPamieci;
import pl.wypozyczalnia.infrastruktura.RepozytoriumSprzetuWPamieci;

import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

/**
 * Wspólne dane dla testów przypadków użycia: repozytoria w pamięci, zatrzymany zegar
 * i publikator zapamiętujący opublikowane zdarzenia.
 */
class SrodowiskoTestowe {

    static final LocalDate DZIS = LocalDate.of(2026, 12, 1);
    static final KlientId JAN = new KlientId("K-1");
    static final SprzetId ROWER = new SprzetId("ROW-1");
    static final SprzetId KAJAK = new SprzetId("KAJ-1");

    final Clock zegar = Clock.fixed(DZIS.atStartOfDay().toInstant(ZoneOffset.UTC), ZoneOffset.UTC);
    final RepozytoriumKlientowWPamieci klienci = new RepozytoriumKlientowWPamieci();
    final RepozytoriumSprzetuWPamieci sprzet = new RepozytoriumSprzetuWPamieci();
    final List<ZdarzenieDomenowe> zdarzenia = new ArrayList<>();
    final PublikatorZdarzen publikator = zdarzenia::add;

    SrodowiskoTestowe() {
        klienci.zapisz(new Klient(JAN, "Jan Kowalski", new Email("jan@poczta.pl")));
        sprzet.zapisz(new Sprzet(ROWER, "Rower górski", KategoriaSprzetu.ROWER, Pieniadze.zl(50)));
        sprzet.zapisz(new Sprzet(KAJAK, "Kajak", KategoriaSprzetu.KAJAK, Pieniadze.zl(80)));
    }

    Klient jan() {
        return klienci.znajdz(JAN).orElseThrow();
    }

    Sprzet sprzet(SprzetId id) {
        return sprzet.znajdz(id).orElseThrow();
    }
}
