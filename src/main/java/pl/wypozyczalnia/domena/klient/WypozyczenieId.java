package pl.wypozyczalnia.domena.klient;

import java.util.Objects;

public record WypozyczenieId(String wartosc) {

    public WypozyczenieId {
        Objects.requireNonNull(wartosc, "Identyfikator wypożyczenia jest wymagany");
    }

    @Override
    public String toString() {
        return wartosc;
    }
}
