package pl.wypozyczalnia.infrastruktura;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.klient.Email;
import pl.wypozyczalnia.domena.klient.KlientId;
import pl.wypozyczalnia.domena.sprzet.SprzetId;
import pl.wypozyczalnia.domena.wspolne.Pieniadze;
import pl.wypozyczalnia.domena.zdarzenia.NaliczonoKare;
import pl.wypozyczalnia.domena.zdarzenia.SerwisZakonczony;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ObserwatorzyZdarzenTest {

    private final Clock zegar = Clock.fixed(Instant.parse("2026-12-01T10:15:00Z"), ZoneOffset.UTC);

    @Test
    @DisplayName("Dziennik przechowuje tylko ostatnie zdarzenia do swojej pojemności")
    void dziennikOgraniczonejPojemnosci() {
        DziennikZdarzen dziennik = new DziennikZdarzen(2, zegar);

        dziennik.obsluz(new SerwisZakonczony(new SprzetId("ROW-1")));
        dziennik.obsluz(new SerwisZakonczony(new SprzetId("ROW-2")));
        dziennik.obsluz(new SerwisZakonczony(new SprzetId("ROW-3")));

        assertEquals(List.of("2026-12-01 10:15:00  Sprzęt ROW-2 wrócił z serwisu",
                "2026-12-01 10:15:00  Sprzęt ROW-3 wrócił z serwisu"), dziennik.wpisy());
    }

    @Test
    @DisplayName("Powiadomienie o karze trafia na adres klienta")
    void powiadomienieOKarze() {
        ByteArrayOutputStream bufor = new ByteArrayOutputStream();
        PowiadomieniaOKarach powiadomienia =
                new PowiadomieniaOKarach(new PrintStream(bufor, true, StandardCharsets.UTF_8));

        powiadomienia.obsluz(new NaliczonoKare(new KlientId("K-1"), new Email("jan@poczta.pl"),
                Pieniadze.zl(75), Pieniadze.zl(75)));

        String tekst = bufor.toString(StandardCharsets.UTF_8);
        assertTrue(tekst.startsWith("[e-mail do jan@poczta.pl] Naliczono karę 75.00 zł"), tekst);
    }
}
