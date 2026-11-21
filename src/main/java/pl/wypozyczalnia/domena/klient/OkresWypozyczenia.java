package pl.wypozyczalnia.domena.klient;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

/**
 * Okres wypożyczenia: od dnia odbioru do planowanego dnia zwrotu.
 * Trwa od 1 do {@value #MAKSYMALNA_LICZBA_DNI} dni.
 */
public record OkresWypozyczenia(LocalDate poczatek, LocalDate koniec) {

    public static final int MAKSYMALNA_LICZBA_DNI = 14;

    public OkresWypozyczenia {
        Objects.requireNonNull(poczatek, "Data początku jest wymagana");
        Objects.requireNonNull(koniec, "Data końca jest wymagana");
        long dni = ChronoUnit.DAYS.between(poczatek, koniec);
        if (dni < 1) {
            throw new NieprawidlowyOkres("Wypożyczenie musi trwać co najmniej 1 dzień");
        }
        if (dni > MAKSYMALNA_LICZBA_DNI) {
            throw new NieprawidlowyOkres(
                    "Wypożyczenie może trwać najwyżej " + MAKSYMALNA_LICZBA_DNI + " dni");
        }
    }

    public static OkresWypozyczenia od(LocalDate poczatek, int liczbaDni) {
        Objects.requireNonNull(poczatek, "Data początku jest wymagana");
        return new OkresWypozyczenia(poczatek, poczatek.plusDays(liczbaDni));
    }

    public int liczbaDni() {
        return (int) ChronoUnit.DAYS.between(poczatek, koniec);
    }

    public int dniSpoznienia(LocalDate dataZwrotu) {
        long dni = ChronoUnit.DAYS.between(koniec, dataZwrotu);
        return (int) Math.max(0, dni);
    }

    @Override
    public String toString() {
        return poczatek + " – " + koniec;
    }
}
