package pl.wypozyczalnia.ui;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CzytnikDanychTest {

    private final ByteArrayOutputStream wyjscie = new ByteArrayOutputStream();

    private CzytnikDanych czytnik(String wpisanyTekst) {
        return new CzytnikDanych(new Scanner(wpisanyTekst),
                new PrintStream(wyjscie, true, StandardCharsets.UTF_8));
    }

    @Test
    @DisplayName("Błędna liczba i liczba spoza zakresu powodują ponowne pytanie")
    void liczbaZPonowieniem() {
        assertEquals(3, czytnik("abc\n99\n3\n").liczba("Ile dni", 1, 14));
        String komunikaty = wyjscie.toString(StandardCharsets.UTF_8);
        assertTrue(komunikaty.contains("To nie jest liczba"));
        assertTrue(komunikaty.contains("zakresu 1–14"));
    }

    @Test
    @DisplayName("Niepoprawna data powoduje ponowne pytanie, pusta odpowiedź daje wartość domyślną")
    void data() {
        LocalDate domyslna = LocalDate.of(2026, 12, 1);
        assertEquals(LocalDate.of(2026, 12, 24), czytnik("24.12.2026\n2026-12-24\n").data("Data", domyslna));
        assertEquals(domyslna, czytnik("\n").data("Data", domyslna));
    }

    @Test
    @DisplayName("Pusty tekst nie jest akceptowany, odpowiedź t/n jest wymagana")
    void tekstITakNie() {
        assertEquals("Jan", czytnik("\n  \nJan\n").tekst("Imię"));
        assertFalse(czytnik("może\nn\n").takNie("Uszkodzony"));
    }

    @Test
    @DisplayName("Koniec danych wejściowych kończy czytanie czytelnym wyjątkiem")
    void koniecWejscia() {
        assertThrows(KoniecWejscia.class, () -> czytnik("").tekst("Imię"));
    }
}
