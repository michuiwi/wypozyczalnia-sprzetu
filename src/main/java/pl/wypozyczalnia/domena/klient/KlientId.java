package pl.wypozyczalnia.domena.klient;

import pl.wypozyczalnia.domena.wspolne.NieprawidloweDane;

public record KlientId(String wartosc) {

    public KlientId {
        if (wartosc == null || wartosc.isBlank()) {
            throw new NieprawidloweDane("Identyfikator klienta nie może być pusty");
        }
        wartosc = wartosc.trim().toUpperCase();
    }

    @Override
    public String toString() {
        return wartosc;
    }
}
