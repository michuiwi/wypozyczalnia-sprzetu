package pl.wypozyczalnia.infrastruktura;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.klient.Email;
import pl.wypozyczalnia.domena.klient.Klient;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.klient.OkresWypozyczenia;
import pl.wypozyczalnia.domena.sprzet.KategoriaSprzetu;
import pl.wypozyczalnia.domena.sprzet.Sprzet;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RepozytoriaWPamieciTest {

    private final RepozytoriumKlientowWPamieci klienci = new RepozytoriumKlientowWPamieci();
    private final RepozytoriumSprzetuWPamieci sprzet = new RepozytoriumSprzetuWPamieci();

    @Test
    @DisplayName("Klienta można odnaleźć po adresie e-mail")
    void wyszukiwanieKlientaPoEmailu() {
        Klient jan = new Klient(new KlientId("K-1"), "Jan Kowalski", new Email("jan@poczta.pl"));
        klienci.zapisz(jan);

        assertEquals(Optional.of(jan), klienci.znajdzPoEmailu(new Email("JAN@poczta.pl")));
        assertEquals(Optional.empty(), klienci.znajdzPoEmailu(new Email("ola@poczta.pl")));
    }

    @Test
    @DisplayName("Repozytorium wskazuje klienta, który ma wypożyczony dany sprzęt")
    void wyszukiwanieWypozyczajacego() {
        Klient jan = new Klient(new KlientId("K-1"), "Jan Kowalski", new Email("jan@poczta.pl"));
        SprzetId rower = new SprzetId("ROW-1");
        jan.wypozycz(rower, OkresWypozyczenia.od(LocalDate.of(2026, 12, 1), 2),
                Pieniadze.zl(50), Pieniadze.zl(100));
        klienci.zapisz(jan);

        assertEquals(Optional.of(jan), klienci.znajdzWypozyczajacego(rower));
        assertEquals(Optional.empty(), klienci.znajdzWypozyczajacego(new SprzetId("NAR-1")));
    }

    @Test
    @DisplayName("Lista dostępnego sprzętu pomija sprzęt wypożyczony")
    void dostepnySprzet() {
        Sprzet rower = new Sprzet(new SprzetId("ROW-1"), "Rower", KategoriaSprzetu.ROWER, Pieniadze.zl(50));
        Sprzet narty = new Sprzet(new SprzetId("NAR-1"), "Narty", KategoriaSprzetu.NARTY, Pieniadze.zl(60));
        narty.wypozycz();
        sprzet.zapisz(rower);
        sprzet.zapisz(narty);

        assertEquals(List.of(rower), sprzet.znajdzDostepne());
    }
}
