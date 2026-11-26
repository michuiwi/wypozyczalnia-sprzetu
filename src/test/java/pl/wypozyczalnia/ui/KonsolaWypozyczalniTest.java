package pl.wypozyczalnia.ui;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wypozyczalnia.domena.wspolne.NieprawidloweDane;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KonsolaWypozyczalniTest {

    private final ByteArrayOutputStream bufor = new ByteArrayOutputStream();
    private final PrintStream wyjscie = new PrintStream(bufor, true, StandardCharsets.UTF_8);
    private final List<String> wykonane = new ArrayList<>();

    private PolecenieMenu polecenie(String opis, Runnable dzialanie) {
        return new PolecenieMenu() {
            @Override
            public String opis() {
                return opis;
            }

            @Override
            public void wykonaj() {
                dzialanie.run();
            }
        };
    }

    private void uruchom(String wpisy, List<PolecenieMenu> polecenia) {
        CzytnikDanych czytnik = new CzytnikDanych(new Scanner(wpisy), wyjscie);
        new KonsolaWypozyczalni(czytnik, wyjscie, polecenia).uruchom();
    }

    @Test
    @DisplayName("Menu numeruje polecenia i uruchamia wybrane, a 0 kończy pracę")
    void wyborPolecenia() {
        uruchom("2\n1\n0\n", List.of(
                polecenie("Pierwsze", () -> wykonane.add("pierwsze")),
                polecenie("Drugie", () -> wykonane.add("drugie"))));

        assertEquals(List.of("drugie", "pierwsze"), wykonane);
        assertTrue(bufor.toString(StandardCharsets.UTF_8).contains("2. Drugie"));
    }

    @Test
    @DisplayName("Błąd biznesowy w poleceniu jest pokazany, a aplikacja działa dalej")
    void bladDomenowyNiePrzerywaPracy() {
        uruchom("1\n1\n0\n", List.of(polecenie("Zawodne", () -> {
            wykonane.add("próba");
            throw new NieprawidloweDane("Niepoprawny adres e-mail: x");
        })));

        assertEquals(2, wykonane.size());
        assertTrue(bufor.toString(StandardCharsets.UTF_8).contains("Błąd: Niepoprawny adres e-mail: x"));
    }
}
