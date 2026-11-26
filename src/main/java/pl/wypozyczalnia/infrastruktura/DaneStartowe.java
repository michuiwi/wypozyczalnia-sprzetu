package pl.wypozyczalnia.infrastruktura;

import pl.wypozyczalnia.domena.klient.Email;
import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.klient.OkresWypozyczenia;
import pl.wypozyczalnia.domena.klient.RepozytoriumKlientow;
import pl.wypozyczalnia.domena.sprzet.FabrykaSprzetu;
import pl.wypozyczalnia.domena.sprzet.KategoriaSprzetu;
import pl.wypozyczalnia.domena.sprzet.RepozytoriumSprzetu;
import pl.wypozyczalnia.domena.sprzet.Sprzet;

import java.time.Clock;
import java.time.LocalDate;

/**
 * Przykładowe dane do demonstracji: stała klientka z historią wypożyczeń,
 * klient z przeterminowanym wypożyczeniem i nowa klientka.
 * Wszystkie dane powstają przez metody domeny, więc spełniają jej reguły.
 */
public final class DaneStartowe {

    private DaneStartowe() {
    }

    public static void zaladuj(RepozytoriumKlientow klienci, RepozytoriumSprzetu sprzet,
                               FabrykaSprzetu fabryka, Clock zegar) {
        LocalDate dzis = LocalDate.now(zegar);

        Sprzet narty = dodaj(sprzet, fabryka.utworz(KategoriaSprzetu.NARTY, "Narty zjazdowe 170 cm"));
        dodaj(sprzet, fabryka.utworz(KategoriaSprzetu.NARTY, "Narty biegowe 190 cm"));
        dodaj(sprzet, fabryka.utworz(KategoriaSprzetu.SNOWBOARD, "Snowboard 155 cm"));
        dodaj(sprzet, fabryka.utworz(KategoriaSprzetu.ROWER, "Rower górski 29\""));
        Sprzet rowerMiejski = dodaj(sprzet, fabryka.utworz(KategoriaSprzetu.ROWER, "Rower miejski"));
        dodaj(sprzet, fabryka.utworz(KategoriaSprzetu.ROWER_ELEKTRYCZNY, "Rower elektryczny trekkingowy"));
        dodaj(sprzet, fabryka.utworz(KategoriaSprzetu.KAJAK, "Kajak dwuosobowy"));

        Klient anna = new Klient(new KlientId("K-1"), "Anna Nowak", new Email("anna.nowak@poczta.pl"));
        for (int miesiac = 5; miesiac >= 1; miesiac--) {
            LocalDate poczatek = dzis.minusMonths(miesiac);
            anna.wypozycz(narty.id(), OkresWypozyczenia.od(poczatek, 2), narty.stawkaDzienna(),
                    narty.stawkaDzienna().razy(2));
            anna.zwroc(narty.id(), poczatek.plusDays(2));
        }
        klienci.zapisz(anna);

        Klient piotr = new Klient(new KlientId("K-2"), "Piotr Wiśniewski", new Email("piotr.w@poczta.pl"));
        rowerMiejski.wypozycz();
        piotr.wypozycz(rowerMiejski.id(), OkresWypozyczenia.od(dzis.minusDays(6), 3),
                rowerMiejski.stawkaDzienna(), rowerMiejski.stawkaDzienna().razy(3));
        klienci.zapisz(piotr);

        klienci.zapisz(new Klient(new KlientId("K-3"), "Maria Zielińska", new Email("maria.z@poczta.pl")));
    }

    private static Sprzet dodaj(RepozytoriumSprzetu sprzet, Sprzet egzemplarz) {
        sprzet.zapisz(egzemplarz);
        return egzemplarz;
    }
}
