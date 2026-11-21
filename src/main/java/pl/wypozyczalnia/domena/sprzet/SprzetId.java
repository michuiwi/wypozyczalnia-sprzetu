package pl.wypozyczalnia.domena.sprzet;

import pl.wypozyczalnia.domena.wspolne.NieprawidloweDane;

public record SprzetId(String wartosc) {

    public SprzetId {
        if (wartosc == null || wartosc.isBlank()) {
            throw new NieprawidloweDane("Identyfikator sprzętu nie może być pusty");
        }
        wartosc = wartosc.trim().toUpperCase();
    }

    @Override
    public String toString() {
        return wartosc;
    }
}
