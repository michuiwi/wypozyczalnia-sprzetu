package pl.wypozyczalnia.bdd;

import pl.wypozyczalnia.aplikacja.DodawanieSprzetu;
import pl.wypozyczalnia.aplikacja.ObslugaSerwisu;
import pl.wypozyczalnia.aplikacja.RejestracjaKlienta;
import pl.wypozyczalnia.aplikacja.WypozyczenieSprzetu;
import pl.wypozyczalnia.aplikacja.ZwrotSprzetu;
import pl.wypozyczalnia.aplikacja.reguly.RegulyWniosku;
import pl.wypozyczalnia.aplikacja.zdarzenia.SynchronicznyPublikatorZdarzen;
import pl.wypozyczalnia.domena.cennik.KalkulatorOplat;
import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.sprzet.FabrykaSprzetu;
import pl.wypozyczalnia.domena.sprzet.Sprzet;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.infrastruktura.RepozytoriumKlientowWPamieci;
import pl.wypozyczalnia.infrastruktura.RepozytoriumSprzetuWPamieci;

import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneOffset;

/**
 * Kompletna wypożyczalnia złożona z prawdziwych przypadków użycia i repozytoriów w pamięci,
 * z zegarem ustawionym na stały dzień – podstawa scenariuszy BDD.
 */
class WypozyczalniaTestowa {

    static final LocalDate DZIS = LocalDate.of(2026, 12, 1);

    private final LocalDate dzis;
    private final RepozytoriumKlientowWPamieci klienci;
    private final RepozytoriumSprzetuWPamieci sprzet;
    private final FabrykaSprzetu fabryka;
    private final SynchronicznyPublikatorZdarzen publikator = new SynchronicznyPublikatorZdarzen();

    final RejestracjaKlienta rejestracja;
    final DodawanieSprzetu dodawanieSprzetu;
    final WypozyczenieSprzetu wypozyczenie;
    final ZwrotSprzetu zwrot;
    final ObslugaSerwisu serwis;

    WypozyczalniaTestowa() {
        this(DZIS, new RepozytoriumKlientowWPamieci(), new RepozytoriumSprzetuWPamieci(), new FabrykaSprzetu());
    }

    private WypozyczalniaTestowa(LocalDate dzis, RepozytoriumKlientowWPamieci klienci,
                                 RepozytoriumSprzetuWPamieci sprzet, FabrykaSprzetu fabryka) {
        this.dzis = dzis;
        this.klienci = klienci;
        this.sprzet = sprzet;
        this.fabryka = fabryka;
        Clock zegar = Clock.fixed(dzis.atStartOfDay().toInstant(ZoneOffset.UTC), ZoneOffset.UTC);
        rejestracja = new RejestracjaKlienta(klienci);
        dodawanieSprzetu = new DodawanieSprzetu(sprzet, fabryka);
        wypozyczenie = new WypozyczenieSprzetu(klienci, sprzet,
                KalkulatorOplat.zDomyslnymiPolitykami(), RegulyWniosku.standardowe(zegar), publikator);
        zwrot = new ZwrotSprzetu(klienci, sprzet, zegar, publikator);
        serwis = new ObslugaSerwisu(sprzet, publikator);
    }

    /** Ta sama wypożyczalnia (te same dane), ale z zegarem przesuniętym o podaną liczbę dni. */
    WypozyczalniaTestowa przesunCzasO(int dni) {
        return new WypozyczalniaTestowa(dzis.plusDays(dni), klienci, sprzet, fabryka);
    }

    LocalDate dzis() {
        return dzis;
    }

    Klient klient(KlientId id) {
        return klienci.znajdz(id).orElseThrow();
    }

    Sprzet sprzet(SprzetId id) {
        return sprzet.znajdz(id).orElseThrow();
    }
}
