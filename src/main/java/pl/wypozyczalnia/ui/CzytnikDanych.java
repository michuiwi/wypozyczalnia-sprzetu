package pl.wypozyczalnia.ui;

import java.io.PrintStream;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Odczytuje dane od użytkownika i ponawia pytanie, dopóki odpowiedź nie będzie poprawna,
 * dzięki czemu błędny format nie przerywa działania aplikacji.
 */
public class CzytnikDanych {

    private final Scanner wejscie;
    private final PrintStream wyjscie;

    public CzytnikDanych(Scanner wejscie, PrintStream wyjscie) {
        this.wejscie = wejscie;
        this.wyjscie = wyjscie;
    }

    public String tekst(String pytanie) {
        while (true) {
            String odpowiedz = linia(pytanie);
            if (!odpowiedz.isEmpty()) {
                return odpowiedz;
            }
            wyjscie.println("  Pole nie może być puste.");
        }
    }

    public String tekstLubDomyslny(String pytanie, String domyslny) {
        String odpowiedz = linia(pytanie);
        return odpowiedz.isEmpty() ? domyslny : odpowiedz;
    }

    public int liczba(String pytanie, int min, int max) {
        while (true) {
            String odpowiedz = linia(pytanie);
            try {
                int wartosc = Integer.parseInt(odpowiedz);
                if (wartosc >= min && wartosc <= max) {
                    return wartosc;
                }
                wyjscie.println("  Podaj liczbę z zakresu " + min + "–" + max + ".");
            } catch (NumberFormatException e) {
                wyjscie.println("  To nie jest liczba całkowita: \"" + odpowiedz + "\".");
            }
        }
    }

    public LocalDate data(String pytanie, LocalDate domyslna) {
        while (true) {
            String odpowiedz = linia(pytanie + " [RRRR-MM-DD, Enter = " + domyslna + "]");
            if (odpowiedz.isEmpty()) {
                return domyslna;
            }
            try {
                return LocalDate.parse(odpowiedz);
            } catch (DateTimeParseException e) {
                wyjscie.println("  Niepoprawna data – użyj formatu RRRR-MM-DD, np. 2026-12-24.");
            }
        }
    }

    public boolean takNie(String pytanie) {
        while (true) {
            String odpowiedz = linia(pytanie + " [t/n]").toLowerCase();
            if (odpowiedz.equals("t")) {
                return true;
            }
            if (odpowiedz.equals("n")) {
                return false;
            }
            wyjscie.println("  Odpowiedz t (tak) lub n (nie).");
        }
    }

    private String linia(String pytanie) {
        wyjscie.print(pytanie + ": ");
        if (!wejscie.hasNextLine()) {
            throw new KoniecWejscia();
        }
        return wejscie.nextLine().trim();
    }
}
