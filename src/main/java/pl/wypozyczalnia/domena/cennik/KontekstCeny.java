package pl.wypozyczalnia.domena.cennik;

import pl.wypozyczalnia.domena.wspolne.Pieniadze;

import java.util.Objects;

/**
 * Dane potrzebne politykom cenowym do wyceny wypożyczenia.
 */
public record KontekstCeny(Pieniadze stawkaDzienna, int liczbaDni, long zakonczoneWypozyczeniaKlienta) {

    public KontekstCeny {
        Objects.requireNonNull(stawkaDzienna, "Stawka dzienna jest wymagana");
    }

    public Pieniadze cenaBazowa() {
        return stawkaDzienna.razy(liczbaDni);
    }
}
